package com.antonio.ejemploconRetrofit;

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

public class ComidaAdapter extends RecyclerView.Adapter<ComidaAdapter.ComidaViewHolder> {

    private List<Comida> comidaList;
    private Context context;

    public ComidaAdapter(Context context, List<Comida> comidaList) {
        this.context = context;
        this.comidaList = comidaList;
    }

    public void setComidas(List<Comida> comidas) {
        this.comidaList = comidas;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ComidaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_comida, parent, false);
        return new ComidaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ComidaViewHolder holder, int position) {
        Comida comida = comidaList.get(position);
        holder.mealName.setText(comida.nombre);
        Glide.with(context)
                .load(comida.imagen)
                .centerCrop()
                .placeholder(R.drawable.ic_launcher_background)
                .into(holder.mealImage);
    }

    @Override
    public int getItemCount() {
        return comidaList != null ? comidaList.size() : 0;
    }

    public static class ComidaViewHolder extends RecyclerView.ViewHolder {
        ImageView mealImage;
        TextView mealName;

        public ComidaViewHolder(@NonNull View itemView) {
            super(itemView);
            mealImage = itemView.findViewById(R.id.imagen_comida);
            mealName = itemView.findViewById(R.id.nombre_comida);
        }
    }
}
