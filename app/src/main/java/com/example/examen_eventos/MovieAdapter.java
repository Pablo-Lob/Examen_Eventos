package com.example.examen_eventos;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.ViewHolder> {

    private List<Pelicula> lista;
    private Context context;
    private boolean esModoGrid = true; // Controla qué vemos
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Pelicula peli);
    }

    public MovieAdapter(Context context, List<Pelicula> lista, OnItemClickListener listener) {
        this.context = context;
        this.lista = lista;
        this.listener = listener;
    }

    public void setLista(List<Pelicula> nuevaLista) {
        this.lista = nuevaLista;
        notifyDataSetChanged();
    }

    public void setModoGrid(boolean esGrid) {
        this.esModoGrid = esGrid;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflamos el diseño de la celda
        View view = LayoutInflater.from(context).inflate(R.layout.item_movie, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Pelicula peli = lista.get(position);

        Glide.with(context).load(peli.getPortada()).into(holder.imgPortada);

        if (esModoGrid) {
            holder.txtTitulo.setVisibility(View.GONE);
        } else {
            holder.txtTitulo.setVisibility(View.VISIBLE);
            holder.txtTitulo.setText(peli.getTitulo());
        }

        holder.itemView.setOnClickListener(v -> listener.onItemClick(peli));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgPortada;
        TextView txtTitulo;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgPortada = itemView.findViewById(R.id.imgMovie);
            txtTitulo = itemView.findViewById(R.id.txtTitle);
        }
    }
}