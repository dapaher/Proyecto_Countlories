package com.example.navigationdrawer;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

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

public class LoginActivity extends AppCompatActivity {
    Button btn_entrar,btn_registro;
    EditText edt_email,edt_clave;
    ProgressBar pg;
    View layout_login;
    CheckBox ckb_guardar;

    PeticionesRed peticionesRed;
    static final String COLA_PETICIONES_LOGIN= "PeticionesLogin";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        Utilidades.evitarCambioOrientacionApaisado(this);

        ckb_guardar = findViewById(R.id.ckb_guardar);
        btn_entrar  = findViewById(R.id.btn_entrar);
        btn_registro= findViewById(R.id.btn_registro);
        edt_email   = findViewById(R.id.edt_email);
        edt_clave   = findViewById(R.id.edt_clave);
        pg          =  findViewById(R.id.progressBar2);
        pg.setVisibility(View.INVISIBLE);
        layout_login = findViewById(R.id.layout_login);
        layout_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Utilidades.ocultarTeclado(LoginActivity.this);
            }
        });

        peticionesRed = PeticionesRed.getInstancia(this);

        SharedPreferences prefs=getSharedPreferences("usuario_login",Context.MODE_PRIVATE);
        boolean guarda_login=prefs.getBoolean("guarda_usuario",false);
        if(guarda_login==true){
            if(!prefs.getString("email_usuario","").equals("") && !prefs.getString("nombre_usuario","").equals("") && prefs.getInt("id_usuario",0)!=0){
                Intent it=new Intent(LoginActivity.this,MainActivity.class);
                startActivity(it);
            }
        }

        //al hacer click en el boton Entrar
        btn_entrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String str_email = edt_email.getText().toString();
                final String str_clave = edt_clave.getText().toString();
                if (str_email.length()==0 || str_clave.length()==0){
                    Toast.makeText(getApplicationContext(),"Debe introducir email y contraseña",Toast.LENGTH_LONG).show();
                }
                else {
                    pg.setVisibility(View.VISIBLE);

                    if (!Utilidades.hayConexionInternet(getApplicationContext())) {
                        pg.setVisibility(View.INVISIBLE);
                        Toast.makeText(getApplicationContext(),"Sin conexión a Internet",Toast.LENGTH_LONG).show();
                        return;
                    }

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
                                                SharedPreferences prefs= getSharedPreferences("usuario_login",Context.MODE_PRIVATE);
                                                SharedPreferences.Editor editor=prefs.edit();
                                                editor.putInt("id_usuario",respuestaLogin.data.getId());
                                                editor.putString("nombre_usuario",respuestaLogin.data.getNombre());
                                                editor.putString("email_usuario",respuestaLogin.data.getEmail());
                                                if(ckb_guardar.isChecked()==true){
                                                    editor.putBoolean("guarda_usuario",true);
                                                }
                                                else{
                                                    editor.putBoolean("guarda_usuario",false);
                                                }
                                                editor.apply();
                                                Toast.makeText(getApplicationContext(),"Login Correcto",Toast.LENGTH_LONG).show();
                                                Intent it=new Intent(LoginActivity.this,MainActivity.class);
                                                startActivity(it);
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

                    jsObjRequest.setTag(COLA_PETICIONES_LOGIN); // nombramos la petición
                    peticionesRed.anhadirPeticionACola(jsObjRequest); // Lanzamos la petición

                }
            }
        });

        btn_registro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent it=new Intent(LoginActivity.this,RegistroActivity.class);
                startActivity(it);
            }
        });

    }

    @Override
    protected void onStop() {
        super.onStop();
        if (peticionesRed!=null) {  // Finalizamos peticiones pendientes
            peticionesRed.getColaPeticiones().cancelAll(COLA_PETICIONES_LOGIN);
        }
    }
}