package com.example.examen_eventos;

import androidx.lifecycle.MutableLiveData;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MovieRepository {
    // Usamos Executor para no bloquear el móvil
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public void getPeliculas(MutableLiveData<List<Pelicula>> liveData) {
        executor.execute(() -> {
            List<Pelicula> lista = new ArrayList<>();
            try {
                // La URL del servidor
                URL url = new URL("https://uax.tionazo.com/pelis/peliculas");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                // Leemos lo que nos manda el servidor
                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();

                // Convertimos el texto a un Array de JSON
                JSONArray jsonArray = new JSONArray(response.toString());

                for (int i = 0; i < jsonArray.length(); i++) {
                    JSONObject obj = jsonArray.getJSONObject(i);

                    // --- AQUÍ ESTÁ EL TRUCO DE LOS ACTORES ---
                    // Como "actores" es una lista ["a", "b"], hay que sacarlo como JSONArray
                    JSONArray actoresArray = obj.getJSONArray("actores");
                    StringBuilder actoresString = new StringBuilder();

                    // Recorremos la lista de actores y los juntamos en un String
                    for (int j = 0; j < actoresArray.length(); j++) {
                        if (j > 0) actoresString.append(", "); // Ponemos coma si no es el primero
                        actoresString.append(actoresArray.getString(j));
                    }

                    // Creamos la peli con los datos ya limpios
                    lista.add(new Pelicula(
                            obj.getString("titulo"),   // Ojo: coincide con el JSON
                            obj.getString("director"), // Coincide con el JSON
                            actoresString.toString(),  // Pasamos la lista convertida a texto
                            obj.getString("portada")   // Coincide con el JSON
                    ));
                }

                // Avisamos a la vista de que ya tenemos los datos
                liveData.postValue(lista);

            } catch (Exception e) {
                e.printStackTrace();
                liveData.postValue(null);
            }
        });
    }
}
