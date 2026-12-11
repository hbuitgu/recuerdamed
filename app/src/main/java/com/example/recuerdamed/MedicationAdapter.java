package com.example.recuerdamed;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.recuerdamed.data.Medication;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class MedicationAdapter extends RecyclerView.Adapter<MedicationAdapter.MedicationViewHolder> {

    private List<Medication> medications = new ArrayList<>();
    private OnDeleteClickListener deleteClickListener;

    public interface OnDeleteClickListener {
        void onDeleteClick(Medication medication);
    }

    public void setOnDeleteClickListener(OnDeleteClickListener listener) {
        this.deleteClickListener = listener;
    }

    public void setMedications(List<Medication> medications) {
        this.medications = medications;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MedicationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_medication, parent, false);
        return new MedicationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MedicationViewHolder holder, int position) {
        Medication med = medications.get(position);
        holder.tvName.setText(med.name);
        holder.tvDose.setText(med.dose);
        holder.tvTime.setText(med.time);

        // Lógica de estado simulada para el diseño (En una app real vendría de la DB)
        if (position == 0) {
            holder.ivStatusIcon.setImageResource(R.drawable.ic_check_circle);
            holder.tvStatusText.setText("Tomado");
        } else {
            holder.ivStatusIcon.setImageResource(R.drawable.ic_clock_pending);
            holder.tvStatusText.setText("Pendiente");
        }

        if (med.imagePath != null && !med.imagePath.isEmpty()) {
            // Si hay foto real, la mostramos en lugar del icono
            Glide.with(holder.itemView.getContext())
                    .load(new File(med.imagePath))
                    .into(holder.ivPhoto);
        } else {
            holder.ivPhoto.setImageResource(R.drawable.ic_pill);
        }

        holder.btnDelete.setOnClickListener(v -> {
            if (deleteClickListener != null) {
                deleteClickListener.onDeleteClick(med);
            }
        });
    }

    @Override
    public int getItemCount() {
        return medications.size();
    }

    static class MedicationViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPhoto, ivStatusIcon;
        TextView tvName, tvDose, tvTime, tvStatusText;
        ImageButton btnDelete;

        public MedicationViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPhoto = itemView.findViewById(R.id.ivMedItemPhoto);
            ivStatusIcon = itemView.findViewById(R.id.ivStatusIcon);
            tvName = itemView.findViewById(R.id.tvMedItemName);
            tvDose = itemView.findViewById(R.id.tvMedItemDose);
            tvTime = itemView.findViewById(R.id.tvMedItemTime);
            tvStatusText = itemView.findViewById(R.id.tvStatusText);
            btnDelete = itemView.findViewById(R.id.btnDeleteMed);
        }
    }
}
