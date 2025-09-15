package com.example.navigationdrawer;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration mAppBarConfiguration; // Barra de acción
    private NavigationView navigationView; // Menú deslizante

    private  NavController navController;  // Controlador menú deslizante

    private DrawerLayout drawer;  // Contenedor principal que incluye toda la interfaz con el menú deslizante
    private boolean pulsadoDosVecesAtrasParaSalir=false; // Para controlar el cierre de la aplicación

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Utilidades.evitarCambioOrientacionApaisado(this);

        setContentView(R.layout.activity_main);

        /* Barra de acción */
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);


        drawer = findViewById(R.id.drawer_layout); // Contenedor principal que incluye toda la interfaz con el menú deslizante
        navigationView = findViewById(R.id.nav_view); // Menú deslizante

        /* IDs fragments(mobile_navigation.xml) == ids del menu deslizante(activity_main_drawer.xml)
           a tener en cuenta para visualizar en la barra de acción
         */
        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_home)
                .setOpenableLayout(drawer)
                .build();

        /* Enlazamos cargador de fragments del menú deslizante (NavController) con barra de acción */
        navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
        NavigationUI.setupWithNavController(navigationView, navController);


        /* Clic sobre un item del menú deslizante */
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                // En MenuItem tenemos el item clicado actual del menú deslizante

                if (menuItem.getItemId() == R.id.nav_salir) {

                    SharedPreferences prefs=getSharedPreferences("usuario_login", Context.MODE_PRIVATE);
                    SharedPreferences.Editor editor= prefs.edit();
                    editor.remove("id_usuario");
                    editor.remove("guarda_usuario");
                    editor.remove("nombre_usuario");
                    editor.remove("email_usuario");
                    editor.apply();
                    finishAffinity();

                }
                else {

                    drawer.closeDrawers(); // Cerramos menú deslizante
                    return true;
                }

               return false;
            }
        });

        SharedPreferences prefs=getSharedPreferences("usuario_login",Context.MODE_PRIVATE);
        String nombre_usuario=prefs.getString("nombre_usuario","");
        String email_usuario=prefs.getString("email_usuario","");

        UtilidadesNavigationDrawer.cambiarCabecera(navigationView, R.drawable.ic_icono_usuario,email_usuario, nombre_usuario);


        // Eventos del menú deslizante
        drawer.addDrawerListener(new DrawerLayout.DrawerListener() {
            @Override
            public void onDrawerSlide(@NonNull View drawerView, float slideOffset) {
                    // Menú deslizante abriéndose
            }

            @Override
            public void onDrawerOpened(@NonNull View drawerView) {
                    // Menú deslizante abierto
            }

            @Override
            public void onDrawerClosed(@NonNull View drawerView) {
                    // Menú deslizante cerrado
            }

            @Override
            public void onDrawerStateChanged(int newState) {

            }
        });

        // Confirmacion de cierre de aplicación
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Fragmentos en la pila de fragmentos
                int count = getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment_content_main).getChildFragmentManager().getBackStackEntryCount();

                if (count == 0) {
                    if (pulsadoDosVecesAtrasParaSalir) { // Ha confirmado con 2 pulsaciones segidas que quiere salir
                        finish();
                    }
                    else {
                        pulsadoDosVecesAtrasParaSalir = true;
                        Toast.makeText(getApplicationContext(), "Por favor, presione ATRAS otra vez para SALIR", Toast.LENGTH_LONG).show();
                        (new TareaCancelaSalidaApp()).execute();
                    }

                } else {
                    navController.popBackStack();
                }
            }
        });

    }

    class TareaCancelaSalidaApp extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... voids) {
            try {
                Thread.sleep(2000);
                pulsadoDosVecesAtrasParaSalir = false;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return null;
        }
    }


    @Override
    public boolean onSupportNavigateUp() {  // Manejo del historial de framentos
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }

}