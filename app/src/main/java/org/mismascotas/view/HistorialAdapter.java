package org.mismascotas.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.mismascotas.R;
import org.mismascotas.model.EventoHistorial;

import java.util.List;

public class HistorialAdapter
        extends RecyclerView.Adapter<HistorialAdapter.ViewHolder> {

    private List<EventoHistorial> lista;

    public HistorialAdapter(List<EventoHistorial> lista) {
        this.lista = lista;
    }

    public void setDatos(List<EventoHistorial> datos) {
        this.lista = datos;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTipoEvento, tvTituloEvento, tvDetalleEvento;

        public ViewHolder(View itemView) {
            super(itemView);
            tvTipoEvento = itemView.findViewById(R.id.tvTipoEvento);
            tvTituloEvento = itemView.findViewById(R.id.tvTituloEvento);
            tvDetalleEvento = itemView.findViewById(R.id.tvDetalleEvento);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_historial, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        EventoHistorial e = lista.get(position);
        holder.tvTipoEvento.setText(e.getFecha() + " · " + e.getTipo());
        holder.tvTituloEvento.setText(e.getTitulo());
        holder.tvDetalleEvento.setText(e.getDetalle());
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }
}
