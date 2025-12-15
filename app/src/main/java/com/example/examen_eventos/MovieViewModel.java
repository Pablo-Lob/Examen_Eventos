package com.example.examen_eventos;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.List;

public class MovieViewModel extends ViewModel {
    private MutableLiveData<List<Pelicula>> peliculas;
    private MovieRepository repo;

    public LiveData<List<Pelicula>> getPeliculas() {
        if (peliculas == null) {
            peliculas = new MutableLiveData<>();
            repo = new MovieRepository();
            // Le pedimos al repo que cargue los datos
            cargarPeliculas();
        }
        return peliculas;
    }

    private void cargarPeliculas() {
        repo.getPeliculas(peliculas);
    }
}