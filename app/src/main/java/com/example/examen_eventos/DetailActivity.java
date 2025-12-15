package com.example.examen_eventos;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ImageView img = findViewById(R.id.imgDetail);
        TextView title = findViewById(R.id.tvDetailTitle);
        TextView desc = findViewById(R.id.tvDetailDesc);

        // Recibimos el objeto
        Pelicula peli = (Pelicula) getIntent().getSerializableExtra("pelicula_data");

        if (peli != null) {
            title.setText(peli.getTitulo());

            String info = "Director: " + peli.getDirector() + "\n\n" +
                    "Reparto: " + peli.getActores();

            desc.setText(info);

            Glide.with(this).load(peli.getPortada()).into(img);
        }
    }
}
