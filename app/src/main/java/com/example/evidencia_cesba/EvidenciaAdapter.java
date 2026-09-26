package com.example.evidencia_cesba;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class EvidenciaAdapter extends RecyclerView.Adapter<EvidenciaAdapter.EvidenciaViewHolder> {

    private final List<Evidencia> evidenciaList;

    public EvidenciaAdapter(List<Evidencia> evidenciaList) {
        this.evidenciaList = evidenciaList;
    }

    @NonNull
    @Override
    public EvidenciaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_evidencia, parent, false);
        return new EvidenciaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EvidenciaViewHolder holder, int position) {
        Evidencia evidencia = evidenciaList.get(position);
        holder.tvFecha.setText("Fecha: " + evidencia.getFechaFormateada());
        holder.tvTitulo.setText(evidencia.getTitulo());
        holder.tvDescripcion.setText(evidencia.getDescripcion());
        if (evidencia.getImagen() != null) {
            holder.ivEvidencia.setImageBitmap(evidencia.getImagen());
        } else {
            holder.ivEvidencia.setImageResource(android.R.drawable.ic_menu_gallery);
        }
    }

    @Override
    public int getItemCount() {
        return evidenciaList.size();
    }

    static class EvidenciaViewHolder extends RecyclerView.ViewHolder {
        ImageView ivEvidencia;
        TextView tvFecha, tvTitulo, tvDescripcion;

        public EvidenciaViewHolder(@NonNull View itemView) {
            super(itemView);
            ivEvidencia = itemView.findViewById(R.id.ivItemEvidencia);
            tvFecha = itemView.findViewById(R.id.tvItemFecha);
            tvTitulo = itemView.findViewById(R.id.tvItemTitulo);
            tvDescripcion = itemView.findViewById(R.id.tvItemDescripcion);
        }
    }
}
