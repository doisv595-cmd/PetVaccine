package com.example.petvaccine.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.petvaccine.R;
import com.example.petvaccine.model.Animal;

import java.util.List;

public class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.ViewHolder> {

    private List<Animal> lista;

    public AnimalAdapter(List<Animal> lista) {
        this.lista = lista;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_animal, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Animal animal = lista.get(position);

        holder.nome.setText(animal.getNome());
        holder.vacina.setText(animal.getVacina());
        holder.data.setText(animal.getData());
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView nome, vacina, data;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            nome = itemView.findViewById(R.id.nomeItem);
            vacina = itemView.findViewById(R.id.vacinaItem);
            data = itemView.findViewById(R.id.dataItem);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();

                if (position != RecyclerView.NO_POSITION) {
                    Animal animal = lista.get(position);

                    Intent intent = new Intent(v.getContext(), com.example.petvaccine.DetalheActivity.class);
                    intent.putExtra("animal", animal);
                    v.getContext().startActivity(intent);
                }
            });
        }
    }
}