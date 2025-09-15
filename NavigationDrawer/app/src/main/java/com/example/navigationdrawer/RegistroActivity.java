package com.example.navigationdrawer;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.example.navigationdrawer.webservice.PeticionesRed;
import com.example.navigationdrawer.webservice.WebService;
import com.example.navigationdrawer.webservice.modelo.Usuario;
import com.example.navigationdrawer.webservice.respuestas.RespuestaLogin;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import org.json.JSONObject;

import java.util.HashMap;

public class RegistroActivity extends AppCompatActivity {

    Button btn_registro;
    EditText edt_email_registro,edt_clave_registro,edt_nombre_registro;
    ProgressBar pg;
    View layout_registro;

    PeticionesRed peticionesRed;
    static final String COLA_PETICIONES_REGISTRO = "PeticionesRegistro";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        Utilidades.evitarCambioOrientacionApaisado(this);

        btn_registro= findViewById(R.id.btn_registro);
        edt_email_registro   = findViewById(R.id.edt_email_registro);
        edt_clave_registro   = findViewById(R.id.edt_clave_registro);
        edt_nombre_registro   = findViewById(R.id.edt_nombre_registro);
        pg          =  findViewById(R.id.progressBar3);
        pg.setVisibility(View.INVISIBLE);
        layout_registro = findViewById(R.id.layout_registro);
        layout_registro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Utilidades.ocultarTeclado(RegistroActivity.this);
            }
        });

        peticionesRed = PeticionesRed.getInstancia(this);
/*
        btn_entrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String str_email = edt_email_registro.getText().toString();
                final String str_clave = edt_clave_registro.getText().toString();
                String str_nombre = edt_nombre_registro.getText().toString();
                if (str_email.length()==0 || str_clave.length()==0 || str_nombre.length()==0){
                    Toast.makeText(getApplicationContext(),"Debe introducir email, contraseña y nombre",Toast.LENGTH_LONG).show();
                }
                else {
                    pg.setVisibility(View.VISIBLE);

                    if (!Utilidades.hayConexionInternet(getApplicationContext())) {
                        pg.setVisibility(View.INVISIBLE);
                        Toast.makeText(getApplicationContext(),"Sin conexión a Internet",Toast.LENGTH_LONG).show();
                        return;
                    }

                    //Me quedé aquí en el registro
                    HashMap<String,String> parametros = new HashMap<String, String>();
                    parametros.put("email",str_email);
                    parametros.put("clave",Utilidades.encriptaMD5(str_clave));

                    String urlPeticion = WebService.URL_Usuarios + Utilidades.generaParametrosURL(parametros);

                    JsonObjectRequest jsObjRequest = new JsonObjectRequest
                            (Request.Method.GET, urlPeticion, null, new Response.Listener<JSONObject>() {

                                @Override
                                public void onResponse(JSONObject response) {

                                    pg.setVisibility(View.INVISIBLE);

                                    // Convertimos JSON a Objetos JAVA
                                    try {
                                        Gson gson = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();
                                        if (response.length()==0){
                                            Log.e("Login","Sin datos de respuesta del servidor");
                                        }
                                        else {

                                            RespuestaLogin respuestaLogin =  gson.fromJson(response.toString(), RespuestaLogin.class);
                                            Usuario usuarioRecibido = respuestaLogin.data;
                                            if (usuarioRecibido!=null) {
                                                //Hacer si existe el usuario
                                            }
                                            else {
                                                Toast.makeText(getApplicationContext(),"El Usuario No Existe ",Toast.LENGTH_LONG).show();
                                            }
                                        }

                                    } catch (Exception e) {
                                        e.printStackTrace();
                                        try {
                                            String estado = response.getString(WebService.JSON.STATUS);
                                            switch (estado) {
                                                case WebService.JSON.ERROR:
                                                    Log.e("Login", "Error:" + response.getString(WebService.JSON.MESSAGE));
                                                    break;
                                                case WebService.JSON.FAIL:
                                                    Log.e("Login", "Fallo: " + response.getString(WebService.JSON.DATA));
                                                    break;
                                            }
                                        }
                                        catch (Exception err) {
                                            err.printStackTrace();
                                            Log.e("Login", "Error al procesar la petición de login");
                                        }
                                    }

                                }
                            }, new Response.ErrorListener() {
                                @Override
                                public void onErrorResponse(VolleyError error) {

                                    pg.setVisibility(View.INVISIBLE);
                                    Log.e("Login","Error en la petición JSON: " + error.toString());

                                }
                            }
                            );

                    jsObjRequest.setTag(COLA_PETICIONES_REGISTRO); // nombramos la petición
                    peticionesRed.anhadirPeticionACola(jsObjRequest); // Lanzamos la petición

                }
            }
        });
 */
        
        btn_registro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Hacer en el click del btn_registro
                String str_email = edt_email_registro.getText().toString();
                final String str_clave = edt_clave_registro.getText().toString();
                String str_nombre = edt_nombre_registro.getText().toString();
                if (str_email.length()==0 || str_clave.length()==0 || str_nombre.length()==0){
                    Toast.makeText(getApplicationContext(),"Debe introducir email, contraseña y nombre",Toast.LENGTH_LONG).show();
                }
                else {
                    pg.setVisibility(View.VISIBLE);

                    if (!Utilidades.hayConexionInternet(getApplicationContext())) {
                        pg.setVisibility(View.INVISIBLE);
                        Toast.makeText(getApplicationContext(),"Sin conexión a Internet",Toast.LENGTH_LONG).show();
                        return;
                    }

                    String urlPeticion = WebService.URL_Usuarios;
                    JSONObject jsonUsuarioARegistrar;
                    try {
                        Usuario usuarioARegistrar = new Usuario(str_email,Utilidades.encriptaMD5(str_clave),str_nombre);
                        Gson gson = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();
                        String textojsonUsuarioARegistrar = gson.toJson(usuarioARegistrar);
                        jsonUsuarioARegistrar = new JSONObject(textojsonUsuarioARegistrar);
                    }
                    catch (Exception e) {
                        pg.setVisibility(View.INVISIBLE);
                        Toast.makeText(getApplicationContext(),"Error al crear JSON a enviar",Toast.LENGTH_LONG).show();
                        return;
                    }

                    JsonObjectRequest jsObjRequest = new JsonObjectRequest
                            (Request.Method.POST, urlPeticion, jsonUsuarioARegistrar, new Response.Listener<JSONObject>() {

                                @Override
                                public void onResponse(JSONObject response) {

                                    pg.setVisibility(View.INVISIBLE);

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
                                                    Toast.makeText(RegistroActivity.this, "El usuario se ha registrado correctamente", Toast.LENGTH_SHORT).show();
                                                    finish();
                                                    break;
                                                case WebService.JSON.ERROR :
                                                    Toast.makeText(RegistroActivity.this, "ERROR", Toast.LENGTH_SHORT).show();
                                                    break;
                                                case WebService.JSON.FAIL :
                                                    Toast.makeText(RegistroActivity.this, "Fallo: "+response.toString(), Toast.LENGTH_SHORT).show();
                                                    break;
                                            }
                                        }

                                    } catch (Exception e) {
                                        e.printStackTrace();
                                        //tv_resultado2.setText("Error al convertir JSON a Objetos JAVA");
                                    }

                                }
                            }, new Response.ErrorListener() {
                                @Override
                                public void onErrorResponse(VolleyError error) {

                                    pg.setVisibility(View.INVISIBLE);
                                    //tv_resultado1.setText("Error en la petición JSON" + error.toString());

                                }
                            }
                            );

                    jsObjRequest.setTag(COLA_PETICIONES_REGISTRO); // nombramos la petición
                    peticionesRed.anhadirPeticionACola(jsObjRequest); // Lanzamos la petición

                }
            }
        });

    }

    @Override
    protected void onStop() {
        super.onStop();
        if (peticionesRed!=null) {  // Finalizamos peticiones pendientes
            peticionesRed.getColaPeticiones().cancelAll(COLA_PETICIONES_REGISTRO);
        }
    }
}