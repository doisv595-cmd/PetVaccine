package com.example.petvaccine.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.petvaccine.R;
import com.example.petvaccine.model.Animal;
import java.util.List;

public class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.MyViewHolder> {

    private List<Animal> lista;

    public AnimalAdapter(List<Animal> lista) {
        this.lista = lista;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemLista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_lista_animal, parent, false);
        return new MyViewHolder(itemLista);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        Animal animal = lista.get(position);
        holder.nome.setText(animal.getNome());
        holder.especie.setText(animal.getVacina());
        holder.emoji.setText(animal.getEmoji());
    }

    @Override
    public int getItemCount() {
        return lista != null ? lista.size() : 0;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView nome, especie, emoji;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            nome = itemView.findViewById(R.id.txtNomeAdapter);
            especie = itemView.findViewById(R.id.txtEspecieAdapter);
            emoji = itemView.findViewById(R.id.txtEmojiAdapter);
        }
    }
}