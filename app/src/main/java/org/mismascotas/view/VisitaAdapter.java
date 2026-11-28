package org.mismascotas.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.mismascotas.R;
import org.mismascotas.model.VisitaVeterinaria;

import java.util.List;

public class VisitaAdapter
        extends RecyclerView.Adapter<VisitaAdapter.ViewHolder> {

    private List<VisitaVeterinaria> lista;

    public VisitaAdapter(List<VisitaVeterinaria> lista) {
        this.lista = lista;
    }

    public void setDatos(List<VisitaVeterinaria> datos) {
        this.lista = datos;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvMotivoVisita, tvDatosVisita, tvDiagnosticoVisita;

        public ViewHolder(View itemView) {
            super(itemView);
            tvMotivoVisita = itemView.findViewById(R.id.tvMotivoVisita);
            tvDatosVisita = itemView.findViewById(R.id.tvDatosVisita);
            tvDiagnosticoVisita = itemView.findViewById(R.id.tvDiagnosticoVisita);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_visita, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        VisitaVeterinaria v = lista.get(position);
        holder.tvMotivoVisita.setText(v.getMotivo());
        holder.tvDatosVisita.setText(v.getFecha() + " - " + v.getVeterinario() + " - S/ " + v.getCosto());
        holder.tvDiagnosticoVisita.setText(v.getDiagnostico());
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }
}
