package org.mismascotas.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.mismascotas.R;
import org.mismascotas.model.Medicamento;
import org.mismascotas.model.ReglasSalud;

import java.util.List;

public class MedicamentoAdapter
        extends RecyclerView.Adapter<MedicamentoAdapter.ViewHolder> {

    private List<Medicamento> lista;

    public MedicamentoAdapter(List<Medicamento> lista) {
        this.lista = lista;
    }

    public void setDatos(List<Medicamento> datos) {
        this.lista = datos;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombreMedicamento, tvDatosMedicamento, tvTomasMedicamento;

        public ViewHolder(View itemView) {
            super(itemView);
            tvNombreMedicamento = itemView.findViewById(R.id.tvNombreMedicamento);
            tvDatosMedicamento = itemView.findViewById(R.id.tvDatosMedicamento);
            tvTomasMedicamento = itemView.findViewById(R.id.tvTomasMedicamento);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_medicamento, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Medicamento m = lista.get(position);
        int tomas = ReglasSalud.totalTomas(m.getFrecuenciaHoras(), m.getDias());
        holder.tvNombreMedicamento.setText(m.getNombre());
        holder.tvDatosMedicamento.setText(m.getDosis() + " cada " + m.getFrecuenciaHoras() + " h por " + m.getDias() + " días");
        holder.tvTomasMedicamento.setText("Desde " + m.getFechaInicio() + " - " + tomas + " tomas en total");
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }
}
