package com.example.examen_eventos;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MovieAdapter adapter;
    private MovieViewModel viewModel;
    private SharedPreferences prefs;

    // Constante para las preferencias
    private static final String PREF_NAME = "ajustes_app";
    private static final String KEY_VISTA = "tipo_vista"; // true = Grid, false = Linear

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Configuración de la Toolbar (Menú)
        setSupportActionBar(findViewById(R.id.toolbar));

        // Inicializamos preferencias
        prefs = getSharedPreferences(PREF_NAME, MODE_PRIVATE);

        recyclerView = findViewById(R.id.recyclerView);

        // Configuramos el Adapter. Le pasamos un listener para el click
        adapter = new MovieAdapter(this, new ArrayList<>(), peli -> {
            // Al hacer click, nos vamos al detalle
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("pelicula_data", peli);
            startActivity(intent);
        });

        recyclerView.setAdapter(adapter);

        // Aplicamos el layout manager guardado
        aplicarLayoutManager();

        // Iniciamos el ViewModel (Arquitectura UD10)
        viewModel = new ViewModelProvider(this).get(MovieViewModel.class);

        // Observamos los cambios. Cuando lleguen los datos del server, actualizamos
        viewModel.getPeliculas().observe(this, peliculas -> {
            if (peliculas != null) {
                adapter.setLista(peliculas);
            } else {
                Toast.makeText(this, "Error cargando pelis", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Menú superior (Settings y Logout)
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_settings) {
            // Cambiamos el modo de vista y guardamos
            boolean esGrid = prefs.getBoolean(KEY_VISTA, true);
            // Invertimos el valor
            prefs.edit().putBoolean(KEY_VISTA, !esGrid).apply();

            // Recargamos la vista
            aplicarLayoutManager();
            return true;
        } else if (id == R.id.action_logout) {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // Método para cambiar entre rejilla y lista según las preferencias
    private void aplicarLayoutManager() {
        boolean esGrid = prefs.getBoolean(KEY_VISTA, true); // Por defecto Grid
        if (esGrid) {
            // Grid de 2 columnas solo imagenes
            recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
            adapter.setModoGrid(true); // Avisamos al adapter para que cambie el diseño de la celda
        } else {
            // Lista vertical con titulo e imagen
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            adapter.setModoGrid(false);
        }
        // Forzamos que se redibuje
        adapter.notifyDataSetChanged();
    }
}