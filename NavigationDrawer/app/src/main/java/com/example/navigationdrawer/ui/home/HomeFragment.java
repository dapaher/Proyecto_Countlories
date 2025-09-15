package com.example.navigationdrawer.ui.home;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.example.navigationdrawer.R;
import com.example.navigationdrawer.Utilidades;
import com.example.navigationdrawer.webservice.PeticionesRed;
import com.example.navigationdrawer.webservice.WebService;
import com.example.navigationdrawer.webservice.modelo.Alimento;
import com.example.navigationdrawer.webservice.modelo.Comida;
import com.example.navigationdrawer.webservice.modelo.Comida_Alimento_Porcion;
import com.example.navigationdrawer.webservice.modelo.Porcion;
import com.example.navigationdrawer.webservice.modelo.Vcomidas;
import com.example.navigationdrawer.webservice.modelo.Vnutrientescomida;
import com.example.navigationdrawer.webservice.respuestas.RespuestaComida;
import com.example.navigationdrawer.webservice.respuestas.RespuestaComidaAlimentoPorcion;
import com.example.navigationdrawer.webservice.respuestas.RespuestaListaAlimentos;
import com.example.navigationdrawer.webservice.respuestas.RespuestaListaPorciones;
import com.example.navigationdrawer.webservice.respuestas.RespuestaListaVComidas;
import com.example.navigationdrawer.webservice.respuestas.RespuestaListaVnutrientesComida;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import org.json.JSONObject;

import java.math.BigDecimal;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;

public class HomeFragment extends Fragment {
    View layout_home_fragment;
    Button btn_anhadir_alimento;
    ImageButton boton_calendario;
    EditText edt_cantidad;
    TextView tv_fecha,tv_desayuno,tv_comida,tv_merienda,tv_cena,tv_calorias,tv_proteinas,tv_carbohidratos,tv_grasas,tv_total_calorias,tv_total_proteinas,tv_total_carbohidratos,tv_total_grasas;
    ListView lvAlimentosComida;
    Spinner spinner_alimentos,spinner_porciones;
    static final String COLA_PETICIONES = "Peticiones";
    String tipo_comida="desayuno";
    String fecha_comida="";
    java.util.Date fecha_comida_insertar;
    int id_comida;

    PeticionesRed peticionesRed;

    private void selectComida(int id_usuario){
        //Obtengo el id_comida si existe para el id_usuario, tipo_comida y fecha del edt_fecha
        HashMap<String,String> parametros = new HashMap<String, String>();
        parametros.put("id_usuario", String.valueOf(id_usuario));
        parametros.put("tipo", tipo_comida);
        parametros.put("fecha", String.valueOf(fecha_comida));
        String urlPeticionComida=WebService.URL_Comidas+Utilidades.generaParametrosURL(parametros);
        JsonObjectRequest jsObjRequestComida = new JsonObjectRequest
                (Request.Method.GET, urlPeticionComida, null, new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
                        // Convertimos JSON a Objetos JAVA
                        try {
                            Gson gson = new GsonBuilder().create();
                            if (response.length()==0){
                                Toast.makeText(getContext(), "Sin datos de comida", Toast.LENGTH_SHORT).show();
                            }
                            else {

                                RespuestaComida respuestaComida =  gson.fromJson(response.toString(), RespuestaComida.class);

                                if(respuestaComida.data==null){
                                    insertComida(id_usuario);
                                }
                                else{
                                    Comida comidaRecibida = respuestaComida.data.get(0);
                                    String estado=respuestaComida.status;
                                    switch (estado){
                                        case "fail":
                                            Toast.makeText(getContext(), "Fallo", Toast.LENGTH_SHORT).show();
                                            break;
                                        case "error":
                                            Toast.makeText(getContext(), "Error", Toast.LENGTH_SHORT).show();
                                            break;
                                    }
                                    if (comidaRecibida!=null) {
                                        id_comida=comidaRecibida.getId();
                                        cargarListViewYNutrientes(id_usuario);
                                    }
                                }

                            }

                        } catch (Exception e) {
                            e.printStackTrace();
                            try {
                                String estado = response.getString(WebService.JSON.STATUS);
                                switch (estado) {
                                    case WebService.JSON.ERROR:
                                        Toast.makeText(getContext(), "ERROR SELECT", Toast.LENGTH_SHORT).show();
                                        break;
                                    case WebService.JSON.FAIL:
                                        Toast.makeText(getContext(), "FALLO SELECT", Toast.LENGTH_SHORT).show();
                                        break;
                                }
                            }
                            catch (Exception err) {
                                Toast.makeText(getContext(), "Excepcion", Toast.LENGTH_SHORT).show();
                                err.printStackTrace();
                            }
                        }
                    }
                }, new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(getContext(), "Error volley", Toast.LENGTH_SHORT).show();
                    }
                }
                );

        jsObjRequestComida.setTag(COLA_PETICIONES); // nombramos la petición
        peticionesRed.anhadirPeticionACola(jsObjRequestComida); // Lanzamos la petición
    }

    private void insertComida(int id_usuario){
        String urlPeticionComida=WebService.URL_Comidas;
        JSONObject jsonComida;
        try {
            Comida comidaAInsertar = new Comida(id_usuario,tipo_comida,fecha_comida_insertar);
            Gson gsoninsert = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();
            String textojsonComidaAInsertar = gsoninsert.toJson(comidaAInsertar);
            jsonComida = new JSONObject(textojsonComidaAInsertar);
        }
        catch (Exception e) {
            Toast.makeText(getContext(),"Error al crear JSON a enviar",Toast.LENGTH_LONG).show();
            return;
        }
        JsonObjectRequest jsObjRequestInsertComida = new JsonObjectRequest
                (Request.Method.POST, urlPeticionComida, jsonComida, new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {

                        // Convertimos JSON a Objetos JAVA
                        try {
                            Gson gson = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();
                            if (response.length()==0){
                                //tv_resultado2.setText("Sin datos" );
                            }
                            else {
                                String estado = response.getString(WebService.JSON.STATUS);
                                switch (estado) {
                                    case WebService.JSON.SUCCESS :
                                        selectComida(id_usuario);
                                        break;
                                    case WebService.JSON.ERROR :
                                        Toast.makeText(getContext(), "ERROR", Toast.LENGTH_SHORT).show();
                                        break;
                                    case WebService.JSON.FAIL :
                                        Toast.makeText(getContext(), "FALLO", Toast.LENGTH_SHORT).show();
                                        break;
                                }
                            }

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {

                    }
                }
                );

        jsObjRequestInsertComida.setTag(COLA_PETICIONES); // nombramos la petición
        peticionesRed.anhadirPeticionACola(jsObjRequestInsertComida); // Lanzamos la petición
    }

    private void deleteEnComidaAlimentoPorcion(int id_alimento,int id_comida,int id_porcion,int cantidad,int id_usuario){
        HashMap<String,String> parametros = new HashMap<String, String>();
        parametros.put("id_alimento", String.valueOf(id_alimento));
        parametros.put("id_comida", String.valueOf(id_comida));
        parametros.put("id_porcion", String.valueOf(id_porcion));
        parametros.put("cantidad", String.valueOf(cantidad));
        String urlPeticionComida=WebService.URL_Comida_Alimento_Porcion+Utilidades.generaParametrosURL(parametros);
        JsonObjectRequest jsObjRequestComida = new JsonObjectRequest
                (Request.Method.DELETE, urlPeticionComida, null, new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
                        // Convertimos JSON a Objetos JAVA
                        try {
                            Gson gson = new GsonBuilder().create(); //.setDateFormat("yyyy-MM-dd") entre GsonBuilder y create
                            if (response.length()==0){
                                Toast.makeText(getContext(), "Sin datos de comida", Toast.LENGTH_SHORT).show();
                            }
                            else {

                                RespuestaComidaAlimentoPorcion respuestaComidaAlimentoPorcion =  gson.fromJson(response.toString(), RespuestaComidaAlimentoPorcion.class);

                                Comida_Alimento_Porcion comidaAlimentoPorcionAEliminar = respuestaComidaAlimentoPorcion.data;
                                String estado= respuestaComidaAlimentoPorcion.status;
                                switch (estado){
                                    case "success":
                                        Toast.makeText(getContext(), "Alimento eliminado correctamente", Toast.LENGTH_SHORT).show();
                                        cargarListViewYNutrientes(id_usuario);
                                        break;
                                    case "fail":
                                        Toast.makeText(getContext(), "Fallo", Toast.LENGTH_SHORT).show();
                                        break;
                                    case "error":
                                        Toast.makeText(getContext(), "Error", Toast.LENGTH_SHORT).show();
                                        break;
                                }
                            }

                        } catch (Exception e) {
                            e.printStackTrace();
                            try {
                                String estado = response.getString(WebService.JSON.STATUS);
                                switch (estado) {
                                    case WebService.JSON.ERROR:
                                        Toast.makeText(getContext(), "ERROR SELECT", Toast.LENGTH_SHORT).show();
                                        break;
                                    case WebService.JSON.FAIL:
                                        Toast.makeText(getContext(), "FALLO SELECT", Toast.LENGTH_SHORT).show();
                                        break;
                                }
                            }
                            catch (Exception err) {
                                err.printStackTrace();
                            }
                        }
                    }
                }, new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(getContext(), "Error volley", Toast.LENGTH_SHORT).show();
                    }
                }
                );

        jsObjRequestComida.setTag(COLA_PETICIONES); // nombramos la petición
        peticionesRed.anhadirPeticionACola(jsObjRequestComida); // Lanzamos la petición
    }

    private void cargarListViewYNutrientes(int id_usuario){
        //Cargo el ListView con los datos si hay para desayuno y fecha por defecto
        HashMap<String,String> parametros_Vcomidas = new HashMap<String, String>();
        parametros_Vcomidas.put("id_comida", String.valueOf(id_comida));
        String urlPeticionVComidas = WebService.URL_Vcomidas + Utilidades.generaParametrosURL(parametros_Vcomidas);

        JsonObjectRequest jsObjRequestVComidas = new JsonObjectRequest
                (Request.Method.GET, urlPeticionVComidas, null, new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
                        // Convertimos JSON a Objetos JAVA
                        try {
                            Gson gson = new GsonBuilder().create();
                            if (response.length()!=0){
                                if(response.isNull("data")){
                                    ArrayList<Vcomidas> listavacia=new ArrayList<>();
                                    ArrayAdapter<Vcomidas> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1, listavacia);
                                    lvAlimentosComida.setAdapter(adapter);
                                }
                                else{
                                    RespuestaListaVComidas respuestaListaVComidas = gson.fromJson(response.toString(), RespuestaListaVComidas.class);
                                    ArrayAdapter<Vcomidas> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1, respuestaListaVComidas.data);
                                    lvAlimentosComida.setAdapter(adapter);
                                }

                            }

                        } catch (Exception e) {
                            e.printStackTrace();
                            try {
                                String estado = response.getString(WebService.JSON.STATUS);
                                switch (estado) {
                                    case WebService.JSON.ERROR:
                                        Toast.makeText(getContext(), "ERROR", Toast.LENGTH_SHORT).show();
                                        break;
                                    case WebService.JSON.FAIL:
                                        Toast.makeText(getContext(), "FALLO", Toast.LENGTH_SHORT).show();
                                        break;
                                }
                            }
                            catch (Exception err) {
                                err.printStackTrace();
                            }
                        }
                    }
                }, new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                    }
                }
                );

        jsObjRequestVComidas.setTag(COLA_PETICIONES); // nombramos la petición
        peticionesRed.anhadirPeticionACola(jsObjRequestVComidas); // Lanzamos la petición


        //Hago ahora select para conseguir la lista de nutrientes calculados y que se vean en los TextViews de los nutrientes.
        HashMap<String,String> parametros_Vnutrientescomida = new HashMap<String, String>();
        parametros_Vnutrientescomida.put("id_comida", String.valueOf(id_comida));
        String urlPeticionVNutrientesComida = WebService.URL_Vnutrientes_Comida + Utilidades.generaParametrosURL(parametros_Vnutrientescomida);

        JsonObjectRequest jsObjRequestVNutrientesComida = new JsonObjectRequest
                (Request.Method.GET, urlPeticionVNutrientesComida, null, new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
                        // Convertimos JSON a Objetos JAVA
                        try {
                            Gson gson = new GsonBuilder().create();
                            if (response.length()!=0){
                                RespuestaListaVnutrientesComida respuestaListaVnutrientesComida = gson.fromJson(response.toString(), RespuestaListaVnutrientesComida.class);
                                List<Vnutrientescomida> listaNutrientesComida=respuestaListaVnutrientesComida.data;
                                BigDecimal totalCaloriasComida= BigDecimal.valueOf(0);
                                BigDecimal totalProteinasComida= BigDecimal.valueOf(0);
                                BigDecimal totalCarbohidratosComida= BigDecimal.valueOf(0);
                                BigDecimal totalGrasasComida= BigDecimal.valueOf(0);

                                for (Vnutrientescomida nutrienteComida:listaNutrientesComida) {
                                    int id_nutriente= nutrienteComida.getId_nutriente();
                                    BigDecimal valor_nutriente=nutrienteComida.getValor_calculado();
                                    switch (id_nutriente){
                                        case 1:
                                            totalCaloriasComida=totalCaloriasComida.add(valor_nutriente);
                                            break;
                                        case 2:
                                            totalCarbohidratosComida=totalCarbohidratosComida.add(valor_nutriente);
                                            break;
                                        case 3:
                                            totalGrasasComida=totalGrasasComida.add(valor_nutriente);
                                            break;
                                        case 4:
                                            totalProteinasComida=totalProteinasComida.add(valor_nutriente);
                                            break;
                                    }
                                }

                                tv_calorias.setText(totalCaloriasComida.toString());
                                tv_proteinas.setText(String.valueOf(totalProteinasComida));
                                tv_carbohidratos.setText(String.valueOf(totalCarbohidratosComida));
                                tv_grasas.setText(String.valueOf(totalGrasasComida));

                            }

                        } catch (Exception e) {
                            e.printStackTrace();
                            try {
                                String estado = response.getString(WebService.JSON.STATUS);
                                switch (estado) {
                                    case WebService.JSON.ERROR:
                                        Toast.makeText(getContext(), "ERROR", Toast.LENGTH_SHORT).show();
                                        break;
                                    case WebService.JSON.FAIL:
                                        Toast.makeText(getContext(), "FALLO", Toast.LENGTH_SHORT).show();
                                        break;
                                }
                            }
                            catch (Exception err) {
                                err.printStackTrace();
                            }
                        }
                    }
                }, new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {

                    }
                }
                );

        jsObjRequestVNutrientesComida.setTag(COLA_PETICIONES); // nombramos la petición
        peticionesRed.anhadirPeticionACola(jsObjRequestVNutrientesComida); // Lanzamos la petición


        //Ahora calculamos los totales
        HashMap<String,String> parametros_totales = new HashMap<String, String>();
        parametros_totales.put("id_usuario", String.valueOf(id_usuario));
        parametros_totales.put("fecha",fecha_comida);
        String urlPeticionTotales = WebService.URL_Totales + Utilidades.generaParametrosURL(parametros_totales);

        JsonObjectRequest jsObjRequestTotales = new JsonObjectRequest
                (Request.Method.GET, urlPeticionTotales, null, new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
                        // Convertimos JSON a Objetos JAVA
                        try {
                            Gson gson = new GsonBuilder().create();
                            if (response.length()!=0){
                                RespuestaListaVnutrientesComida respuestaListaVnutrientesComida = gson.fromJson(response.toString(), RespuestaListaVnutrientesComida.class);
                                List<Vnutrientescomida> listaNutrientesComida=respuestaListaVnutrientesComida.data;
                                BigDecimal totalCaloriasComida= BigDecimal.valueOf(0);
                                BigDecimal totalProteinasComida= BigDecimal.valueOf(0);
                                BigDecimal totalCarbohidratosComida= BigDecimal.valueOf(0);
                                BigDecimal totalGrasasComida= BigDecimal.valueOf(0);

                                for (Vnutrientescomida nutrienteComida:listaNutrientesComida) {
                                    int id_nutriente= nutrienteComida.getId_nutriente();
                                    BigDecimal valor_nutriente=nutrienteComida.getValor_calculado();
                                    switch (id_nutriente){
                                        case 1:
                                            totalCaloriasComida=totalCaloriasComida.add(valor_nutriente);
                                            break;
                                        case 2:
                                            totalCarbohidratosComida=totalCarbohidratosComida.add(valor_nutriente);
                                            break;
                                        case 3:
                                            totalGrasasComida=totalGrasasComida.add(valor_nutriente);
                                            break;
                                        case 4:
                                            totalProteinasComida=totalProteinasComida.add(valor_nutriente);
                                            break;
                                    }
                                }

                                tv_total_calorias.setText("("+totalCaloriasComida.toString()+")");
                                tv_total_proteinas.setText("("+String.valueOf(totalProteinasComida)+")");
                                tv_total_carbohidratos.setText("("+String.valueOf(totalCarbohidratosComida)+")");
                                tv_total_grasas.setText("("+String.valueOf(totalGrasasComida)+")");

                            }

                        } catch (Exception e) {
                            e.printStackTrace();
                            try {
                                String estado = response.getString(WebService.JSON.STATUS);
                                switch (estado) {
                                    case WebService.JSON.ERROR:
                                        Toast.makeText(getContext(), "ERROR", Toast.LENGTH_SHORT).show();
                                        break;
                                    case WebService.JSON.FAIL:
                                        Toast.makeText(getContext(), "FALLO", Toast.LENGTH_SHORT).show();
                                        break;
                                }
                            }
                            catch (Exception err) {
                                err.printStackTrace();
                            }
                        }
                    }
                }, new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {

                    }
                }
                );

        jsObjRequestTotales.setTag(COLA_PETICIONES); // nombramos la petición
        peticionesRed.anhadirPeticionACola(jsObjRequestTotales); // Lanzamos la petición

    }


    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_home, container, false);
        tv_fecha = root.findViewById(R.id.tv_fecha);
        tv_desayuno =  root.findViewById(R.id.tv_desayuno);
        tv_comida =  root.findViewById(R.id.tv_comida);
        tv_merienda =  root.findViewById(R.id.tv_merienda);
        tv_cena =  root.findViewById(R.id.tv_cena);
        tv_calorias =  root.findViewById(R.id.tv_calorias);
        tv_proteinas =  root.findViewById(R.id.tv_proteinas);
        tv_carbohidratos =  root.findViewById(R.id.tv_carbohidratos);
        tv_grasas =  root.findViewById(R.id.tv_grasas);
        tv_total_calorias = root.findViewById(R.id.tv_total_calorias);
        tv_total_proteinas = root.findViewById(R.id.tv_total_proteinas);
        tv_total_carbohidratos = root.findViewById(R.id.tv_total_carbohidratos);
        tv_total_grasas = root.findViewById(R.id.tv_total_grasas);
        edt_cantidad = root.findViewById(R.id.edt_cantidad);
        btn_anhadir_alimento=root.findViewById(R.id.btn_anhadir_alimento);
        boton_calendario=root.findViewById(R.id.boton_calendario);
        layout_home_fragment=root.findViewById(R.id.layout_home_fragment);

        peticionesRed=PeticionesRed.getInstancia(this.getContext());
        lvAlimentosComida =root.findViewById(R.id.lvAlimentosComida);
        spinner_alimentos=root.findViewById(R.id.spinner_alimentos);
        spinner_porciones=root.findViewById(R.id.spinner_porciones);

        //Cogemos de las preferencias el id del usuario para tenerlo ya guardado. Siempre va a tener un valor válido ya que al hacer el login siempre va a guardarlo.
        SharedPreferences prefs= getActivity().getSharedPreferences("usuario_login", Context.MODE_PRIVATE);
        int id_usuario=prefs.getInt("id_usuario",0);

        // Obtengo la fecha actual y luego la formateo para convertirla a un String y ponerla en edt_fecha.
        long millis = System.currentTimeMillis();
        Date fechaActual = new java.sql.Date(millis);

        SimpleDateFormat formateadorFecha = new SimpleDateFormat("yyyy-MM-dd");
        fecha_comida = formateadorFecha.format(fechaActual);
        tv_fecha.setText(fecha_comida);


        try {
            fecha_comida_insertar=formateadorFecha.parse(fecha_comida);
        } catch (ParseException e) {
            e.printStackTrace();
        }



        // Por defecto quiero que el tv_desayuno aparezca seleccionado para mostrar los alimentos.
        tv_desayuno.setBackgroundColor(getResources().getColor(R.color.gris_botones));

        // También quiero que busque a ver si exisite una comida y si no es así que la cree con la fecha
        //Obtengo el id_comida si existe para el id_usuario, tipo_comida y fecha del edt_fecha

        if(Utilidades.hayConexionInternet(getContext())==true){
            selectComida(id_usuario);

            //Seleccionamos todos los datos de la tabla alimentos y los mostramos en el spinner_alimentos
            String urlPeticionSpinnerAlimentos = WebService.URL_Alimentos;// + Utilidades.generaParametrosURL(parametros);

            JsonObjectRequest jsObjRequestSpinnerAlimentos = new JsonObjectRequest
                    (Request.Method.GET, urlPeticionSpinnerAlimentos, null, new Response.Listener<JSONObject>() {

                        @Override
                        public void onResponse(JSONObject response) {

                            // Convertimos JSON a Objetos JAVA
                            try {
                                Gson gson = new GsonBuilder().create();
                                if (response.length()!=0){
                                    RespuestaListaAlimentos respuestaListaAlimentos = gson.fromJson(response.toString(), RespuestaListaAlimentos.class);
                                    ArrayAdapter<Alimento> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1,respuestaListaAlimentos.data);
                                    spinner_alimentos.setAdapter(adapter);
                                }

                            } catch (Exception e) {
                                e.printStackTrace();
                                try {
                                    String estado = response.getString(WebService.JSON.STATUS);
                                    switch (estado) {
                                        case WebService.JSON.ERROR:
                                            break;
                                        case WebService.JSON.FAIL:
                                            break;
                                    }
                                }
                                catch (Exception err) {
                                    err.printStackTrace();
                                }
                            }
                        }
                    }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {

                        }
                    }
                    );

            jsObjRequestSpinnerAlimentos.setTag(COLA_PETICIONES); // nombramos la petición
            peticionesRed.anhadirPeticionACola(jsObjRequestSpinnerAlimentos); // Lanzamos la petición


            // Seleccionamos todos los datos de la tabla porciones y los mostramos en el spinner_porciones
            String urlPeticionSpinnerPorciones = WebService.URL_Porciones;// + Utilidades.generaParametrosURL(parametros);

            JsonObjectRequest jsObjRequestSpinnerPorciones = new JsonObjectRequest
                    (Request.Method.GET, urlPeticionSpinnerPorciones, null, new Response.Listener<JSONObject>() {

                        @Override
                        public void onResponse(JSONObject response) {

                            // Convertimos JSON a Objetos JAVA
                            try {
                                Gson gson = new GsonBuilder().create();
                                if (response.length()!=0){
                                    RespuestaListaPorciones respuestaListaPorciones = gson.fromJson(response.toString(), RespuestaListaPorciones.class);
                                    ArrayAdapter<Porcion> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1,respuestaListaPorciones.data);
                                    spinner_porciones.setAdapter(adapter);
                                }

                            } catch (Exception e) {
                                e.printStackTrace();
                                try {
                                    String estado = response.getString(WebService.JSON.STATUS);
                                    switch (estado) {
                                        case WebService.JSON.ERROR:
                                            break;
                                        case WebService.JSON.FAIL:
                                            break;
                                    }
                                }
                                catch (Exception err) {
                                    err.printStackTrace();
                                }
                            }
                        }
                    }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {

                        }
                    }
                    );

            jsObjRequestSpinnerPorciones.setTag(COLA_PETICIONES); // nombramos la petición
            peticionesRed.anhadirPeticionACola(jsObjRequestSpinnerPorciones); // Lanzamos la petición
        }
        else Toast.makeText(getContext(), "No hay conexión a Internet", Toast.LENGTH_SHORT).show();
        


        //Genero a través de un botón al lado del edt_fecha un DatePickerDialog para escoger más fácilmente la fecha.
        //Creo primero el listener
        DatePickerDialog.OnDateSetListener listenerCalendario = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                tv_fecha.setText(year+"-"+(monthOfYear+1)+"-"+dayOfMonth);

                fecha_comida=tv_fecha.getText().toString();
                try {
                    fecha_comida_insertar=formateadorFecha.parse(fecha_comida);
                } catch (ParseException e) {
                    e.printStackTrace();
                }

                tv_calorias.setText("0");
                tv_carbohidratos.setText("0");
                tv_grasas.setText("0");
                tv_proteinas.setText("0");
                tv_total_calorias.setText("(0)");
                tv_total_carbohidratos.setText("(0)");
                tv_total_grasas.setText("(0)");
                tv_total_proteinas.setText("(0)");

                if(Utilidades.hayConexionInternet(getContext())==true){
                    selectComida(id_usuario);
                }
                else Toast.makeText(getContext(), "No hay conexión a Internet", Toast.LENGTH_SHORT).show();
            }
        };

        boton_calendario.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Obtenemos la fecha actual
                Calendar c = Calendar.getInstance();
                int anho = c.get(Calendar.YEAR);
                int mes = c.get(Calendar.MONTH);
                int dia = c.get(Calendar.DAY_OF_MONTH);
                // Creamos la ventana de diálogo
                DatePickerDialog dp = new DatePickerDialog(getContext(), listenerCalendario, anho, mes, dia);
                dp.setTitle("Fecha comida");
                dp.show();
            }
        });



        //Al hacer click en Desayuno
        tv_desayuno.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tipo_comida="desayuno";
                tv_desayuno.setBackgroundColor(getResources().getColor(R.color.gris_botones));
                tv_comida.setBackgroundColor(Color.WHITE);
                tv_merienda.setBackgroundColor(Color.WHITE);
                tv_cena.setBackgroundColor(Color.WHITE);

                tv_calorias.setText("0");
                tv_carbohidratos.setText("0");
                tv_grasas.setText("0");
                tv_proteinas.setText("0");
                tv_total_calorias.setText("(0)");
                tv_total_carbohidratos.setText("(0)");
                tv_total_grasas.setText("(0)");
                tv_total_proteinas.setText("(0)");

                fecha_comida=tv_fecha.getText().toString();
                try {
                    fecha_comida_insertar=formateadorFecha.parse(fecha_comida);
                } catch (ParseException e) {
                    e.printStackTrace();
                }

                if(Utilidades.hayConexionInternet(getContext())==true){
                    selectComida(id_usuario);
                }
                else Toast.makeText(getContext(), "No hay conexión a Internet", Toast.LENGTH_SHORT).show();
            }
        });



        //Al hacer click en Comida
        tv_comida.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tipo_comida="comida";
                tv_comida.setBackgroundColor(getResources().getColor(R.color.gris_botones));
                tv_desayuno.setBackgroundColor(Color.WHITE);
                tv_merienda.setBackgroundColor(Color.WHITE);
                tv_cena.setBackgroundColor(Color.WHITE);

                tv_calorias.setText("0");
                tv_carbohidratos.setText("0");
                tv_grasas.setText("0");
                tv_proteinas.setText("0");
                tv_total_calorias.setText("(0)");
                tv_total_carbohidratos.setText("(0)");
                tv_total_grasas.setText("(0)");
                tv_total_proteinas.setText("(0)");

                fecha_comida=tv_fecha.getText().toString();
                try {
                    fecha_comida_insertar=formateadorFecha.parse(fecha_comida);
                } catch (ParseException e) {
                    e.printStackTrace();
                }

                if(Utilidades.hayConexionInternet(getContext())==true){
                    selectComida(id_usuario);
                }
                else Toast.makeText(getContext(), "No hay conexión a Internet", Toast.LENGTH_SHORT).show();
            }
        });

        //Al hacer click en Merienda
        tv_merienda.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tipo_comida="merienda";
                tv_merienda.setBackgroundColor(getResources().getColor(R.color.gris_botones));
                tv_desayuno.setBackgroundColor(Color.WHITE);
                tv_comida.setBackgroundColor(Color.WHITE);
                tv_cena.setBackgroundColor(Color.WHITE);

                tv_calorias.setText("0");
                tv_carbohidratos.setText("0");
                tv_grasas.setText("0");
                tv_proteinas.setText("0");
                tv_total_calorias.setText("(0)");
                tv_total_carbohidratos.setText("(0)");
                tv_total_grasas.setText("(0)");
                tv_total_proteinas.setText("(0)");

                fecha_comida=tv_fecha.getText().toString();
                try {
                    fecha_comida_insertar=formateadorFecha.parse(fecha_comida);
                } catch (ParseException e) {
                    e.printStackTrace();
                }

                if(Utilidades.hayConexionInternet(getContext())==true){
                    selectComida(id_usuario);
                }
                else Toast.makeText(getContext(), "No hay conexión a Internet", Toast.LENGTH_SHORT).show();
            }
        });

        //Al hacer click en Cena
        tv_cena.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tipo_comida="cena";
                tv_cena.setBackgroundColor(getResources().getColor(R.color.gris_botones));
                tv_desayuno.setBackgroundColor(Color.WHITE);
                tv_comida.setBackgroundColor(Color.WHITE);
                tv_merienda.setBackgroundColor(Color.WHITE);

                tv_calorias.setText("0");
                tv_carbohidratos.setText("0");
                tv_grasas.setText("0");
                tv_proteinas.setText("0");
                tv_total_calorias.setText("(0)");
                tv_total_carbohidratos.setText("(0)");
                tv_total_grasas.setText("(0)");
                tv_total_proteinas.setText("(0)");

                fecha_comida=tv_fecha.getText().toString();
                try {
                    fecha_comida_insertar=formateadorFecha.parse(fecha_comida);
                } catch (ParseException e) {
                    e.printStackTrace();
                }

                if(Utilidades.hayConexionInternet(getContext())==true){
                    selectComida(id_usuario);
                }
                else Toast.makeText(getContext(), "No hay conexión a Internet", Toast.LENGTH_SHORT).show();
            }
        });

        //Al hacer click en el boton de añadir alimento
        btn_anhadir_alimento.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(edt_cantidad.getText().toString().equals("") || Integer.valueOf(edt_cantidad.getText().toString())<1){
                    Toast.makeText(getContext(), "Se necesita cantidad de alimento válida", Toast.LENGTH_SHORT).show();
                    edt_cantidad.setText("");
                }
                else{
                    if(Utilidades.hayConexionInternet(getContext())==true){
                        Alimento alimento_seleccionado= (Alimento) spinner_alimentos.getSelectedItem();
                        Porcion porcion_seleccionada= (Porcion) spinner_porciones.getSelectedItem();
                        int id_alimento_seleccionado=alimento_seleccionado.getId();
                        int id_porcion_seleccionada= porcion_seleccionada.getId();

                        if (!Utilidades.hayConexionInternet(getContext())) {
                            Toast.makeText(getContext(),"Sin conexión a Internet",Toast.LENGTH_LONG).show();
                            return;
                        }

                        //Preparamos los parámetros de la URL


                        String urlPeticion = WebService.URL_Comida_Alimento_Porcion;
                        JSONObject jsonAlimentoComidaAInsertar;
                        try {
                            Comida_Alimento_Porcion alimentoComidaAInsertar = new Comida_Alimento_Porcion(id_alimento_seleccionado,
                                    id_comida,id_porcion_seleccionada,Integer.valueOf(edt_cantidad.getText().toString()));
                            Gson gson = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();
                            String textojsonAlimentoComidaAInsertar = gson.toJson(alimentoComidaAInsertar);
                            jsonAlimentoComidaAInsertar = new JSONObject(textojsonAlimentoComidaAInsertar);
                        }
                        catch (Exception e) {
                            Toast.makeText(getContext(),"Error al crear JSON a enviar",Toast.LENGTH_LONG).show();
                            return;
                        }

                        JsonObjectRequest jsObjRequest = new JsonObjectRequest
                                (Request.Method.POST, urlPeticion, jsonAlimentoComidaAInsertar, new Response.Listener<JSONObject>() {

                                    @Override
                                    public void onResponse(JSONObject response) {

                                        // Convertimos JSON a Objetos JAVA
                                        try {
                                            Gson gson = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();
                                            if (response.length()!=0){
                                                String estado = response.getString(WebService.JSON.STATUS);
                                                switch (estado) {
                                                    case WebService.JSON.SUCCESS :
                                                        Toast.makeText(getContext(), "Alimento insertado correctamente.", Toast.LENGTH_SHORT).show();
                                                        cargarListViewYNutrientes(id_usuario);

                                                        break;
                                                    case WebService.JSON.ERROR :
                                                        Toast.makeText(getContext(), "Error al insertar:" + response.getString(WebService.JSON.MESSAGE), Toast.LENGTH_SHORT).show();
                                                        break;
                                                    case WebService.JSON.FAIL :
                                                        Toast.makeText(getContext(), "Fallo al insertar: " + response.getString(WebService.JSON.DATA), Toast.LENGTH_SHORT).show();
                                                        tv_calorias.setText(response.getString(WebService.JSON.DATA));
                                                        break;
                                                }
                                            }

                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }

                                    }
                                }, new Response.ErrorListener() {
                                    @Override
                                    public void onErrorResponse(VolleyError error) {
                                        Toast.makeText(getContext(), "Error en la petición JSON"+error.toString(), Toast.LENGTH_SHORT).show();
                                    }
                                }
                                );

                        jsObjRequest.setTag(COLA_PETICIONES); // nombramos la petición
                        peticionesRed.anhadirPeticionACola(jsObjRequest); // Lanzamos la petición
                        edt_cantidad.setText("");
                    }
                }

            }
        });

        lvAlimentosComida.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                Vcomidas vcomidaSeleccionada= (Vcomidas) parent.getItemAtPosition(position);

                AlertDialog.Builder datosDialog = new AlertDialog.Builder(getContext());
                datosDialog.setTitle("Atención");
                // datosDialog.setIcon(R.drawable.icon);
                datosDialog.setMessage("¿Desea eliminar el alimento seleccionado?");
                datosDialog.setPositiveButton("Sí", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        int idAlimentoAEliminar=vcomidaSeleccionada.getId_alimento();
                        int idComidaAEliminar=vcomidaSeleccionada.getId_comida();
                        int idPorcionAEliminar=vcomidaSeleccionada.getId_porcion();
                        int cantidadAEliminar=vcomidaSeleccionada.getCantidad();
                        if(Utilidades.hayConexionInternet(getContext())==true){
                            tv_calorias.setText("0");
                            tv_carbohidratos.setText("0");
                            tv_grasas.setText("0");
                            tv_proteinas.setText("0");
                            tv_total_calorias.setText("(0)");
                            tv_total_carbohidratos.setText("(0)");
                            tv_total_grasas.setText("(0)");
                            tv_total_proteinas.setText("(0)");

                            deleteEnComidaAlimentoPorcion(idAlimentoAEliminar,idComidaAEliminar,idPorcionAEliminar,cantidadAEliminar,id_usuario);
                        }
                        else Toast.makeText(getContext(), "No hay conexión a Internet", Toast.LENGTH_SHORT).show();

                    }
                });
                datosDialog.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                    }
                });
                datosDialog.create().show();

                return false;
            }
        });

        //Para que cuando haga click el usuario en el layout principal del fragmento se quite el teclado
        layout_home_fragment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Utilidades.ocultarTeclado(getActivity());
            }
        });


        return root;

    }

    @Override
    public void onStop() {
        super.onStop();
        if (peticionesRed!=null) {  // Finalizamos peticiones pendientes
            peticionesRed.getColaPeticiones().cancelAll(COLA_PETICIONES);
        }
    }
}