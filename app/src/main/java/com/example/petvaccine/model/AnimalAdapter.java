package com.example.petvaccine.model;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.petvaccine.R;
import java.util.List;

public class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.MyViewHolder> {

    private List<Animal> listaAnimais;

    public AnimalAdapter(List<Animal> lista) {
        this.listaAnimais = lista;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Agora ele vai encontrar o arquivo que você acabou de criar!
        View itemLista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_lista_animal, parent, false);
        return new MyViewHolder(itemLista);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        Animal animal = listaAnimais.get(position);
        holder.txtNome.setText(animal.getNome());
        holder.txtEspecie.setText(animal.getEspecie());
    }

    @Override
    public int getItemCount() {
        return listaAnimais.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView txtNome, txtEspecie;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            // Estes nomes txtNomeAdapter e txtEspecieAdapter estão no XML novo!
            txtNome = itemView.findViewById(R.id.txtNomeAdapter);
            txtEspecie = itemView.findViewById(R.id.txtEspecieAdapter);
        }
    }
}