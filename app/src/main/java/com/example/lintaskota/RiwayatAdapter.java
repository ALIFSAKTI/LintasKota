package com.example.lintaskota;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RiwayatAdapter extends RecyclerView.Adapter<RiwayatAdapter.ViewHolder> {
    private List<Tiket> tiketList;

    public RiwayatAdapter(List<Tiket> tiketList) {
        this.tiketList = tiketList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_riwayat, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Tiket tiket = tiketList.get(position);

        String rute = tiket.getRute();
        if (rute != null && rute.contains(" -> ")) {
            String[] parts = rute.split(" -> ");
            if (parts.length >= 2) {
                holder.tvFrom.setText(parts[0]);
                holder.tvTo.setText(parts[1]);
            } else {
                holder.tvFrom.setText(rute);
                holder.tvTo.setText("-");
            }
        } else {
            holder.tvFrom.setText(rute != null ? rute : "-");
            holder.tvTo.setText("-");
        }

        holder.tvOrderDate.setText(tiket.getTanggal());
        holder.tvStatus.setText(tiket.getStatus());
    }

    @Override
    public int getItemCount() { return tiketList.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvFrom, tvTo, tvOrderDate, tvStatus;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvFrom = itemView.findViewById(R.id.tvFrom);
            tvTo = itemView.findViewById(R.id.tvTo);
            tvOrderDate = itemView.findViewById(R.id.tvOrderDate);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }
}