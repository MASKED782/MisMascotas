package org.mismascotas.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.mismascotas.R;
import org.mismascotas.model.Mascota;

import java.util.List;

public class MascotaAdapter
        extends RecyclerView.Adapter<MascotaAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(Mascota mascota);
    }

    private List<Mascota> lista;
    private final OnItemClickListener listener;

    public MascotaAdapter(List<Mascota> lista, OnItemClickListener listener) {
        this.lista = lista;
        this.listener = listener;
    }

    public void setDatos(List<Mascota> datos) {
        this.lista = datos;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombreMascota, tvEspecieRaza;

        public ViewHolder(View itemView) {
            super(itemView);
            tvNombreMascota = itemView.findViewById(R.id.tvNombreMascota);
            tvEspecieRaza = itemView.findViewById(R.id.tvEspecieRaza);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_mascota, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Mascota m = lista.get(position);
        holder.tvNombreMascota.setText(m.getNombre());
        holder.tvEspecieRaza.setText(m.getEspecie() + " - " + m.getRaza());
        holder.itemView.setOnClickListener(v -> listener.onItemClick(m));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }
}
