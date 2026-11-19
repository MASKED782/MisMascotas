package org.mismascotas.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.mismascotas.R;
import org.mismascotas.model.Vacuna;

import java.util.List;

public class VacunaAdapter
        extends RecyclerView.Adapter<VacunaAdapter.ViewHolder> {

    private List<Vacuna> lista;

    public VacunaAdapter(List<Vacuna> lista) {
        this.lista = lista;
    }

    public void setDatos(List<Vacuna> datos) {
        this.lista = datos;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombreVacuna, tvDatosVacuna;

        public ViewHolder(View itemView) {
            super(itemView);
            tvNombreVacuna = itemView.findViewById(R.id.tvNombreVacuna);
            tvDatosVacuna = itemView.findViewById(R.id.tvDatosVacuna);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_vacuna, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Vacuna v = lista.get(position);
        holder.tvNombreVacuna.setText(v.getNombre());
        holder.tvDatosVacuna.setText(v.getDosis() + " - " + v.getFecha() + " - Lote " + v.getLote());
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }
}
