package org.mismascotas.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.mismascotas.R;
import org.mismascotas.model.Consejo;

import java.util.List;

public class ConsejoAdapter
        extends RecyclerView.Adapter<ConsejoAdapter.ViewHolder> {

    private List<Consejo> lista;

    public ConsejoAdapter(List<Consejo> lista) {
        this.lista = lista;
    }

    public void setDatos(List<Consejo> datos) {
        this.lista = datos;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTituloConsejo, tvDescripcionConsejo;

        public ViewHolder(View itemView) {
            super(itemView);
            tvTituloConsejo = itemView.findViewById(R.id.tvTituloConsejo);
            tvDescripcionConsejo = itemView.findViewById(R.id.tvDescripcionConsejo);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_consejo, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Consejo c = lista.get(position);
        holder.tvTituloConsejo.setText(c.getTitulo());
        holder.tvDescripcionConsejo.setText(c.getDescripcion());
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }
}
