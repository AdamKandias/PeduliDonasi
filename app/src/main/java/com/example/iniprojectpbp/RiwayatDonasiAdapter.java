package com.example.iniprojectpbp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class RiwayatDonasiAdapter extends RecyclerView.Adapter<RiwayatDonasiAdapter.ViewHolder> {

    private final List<Donasi> listDonasi;
    private final OnDonasiClickListener listener;

    public interface OnDonasiClickListener {
        void onDonasiClick(Donasi donasi);
    }

    public RiwayatDonasiAdapter(List<Donasi> listDonasi, OnDonasiClickListener listener) {
        this.listDonasi = listDonasi;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_riwayat_donasi, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Donasi donasi = listDonasi.get(position);
        
        holder.tvKampanyeNama.setText(donasi.getKampanyeNama());
        holder.tvJumlah.setText(formatCurrency(donasi.getJumlah()));
        holder.tvTanggal.setText(donasi.getTanggal());
        
        // Set status dengan warna
        String status = donasi.getStatus();
        holder.tvStatus.setText(status.toUpperCase());
        
        int statusColor;
        switch (status.toLowerCase()) {
            case "success":
                statusColor = R.color.success_color;
                break;
            case "pending":
                statusColor = R.color.warning_color;
                break;
            case "failed":
                statusColor = R.color.error_color;
                break;
            default:
                statusColor = R.color.text_secondary;
                break;
        }
        holder.tvStatus.setTextColor(holder.itemView.getContext().getResources().getColor(statusColor));
        
        // Set metode pembayaran
        String metodePembayaran = donasi.getMetodePembayaran();
        switch (metodePembayaran) {
            case "bank_transfer":
                holder.tvMetodePembayaran.setText("Bank Transfer");
                break;
            case "ewallet":
                holder.tvMetodePembayaran.setText("E-Wallet");
                break;
            case "qris":
                holder.tvMetodePembayaran.setText("QRIS");
                break;
            default:
                holder.tvMetodePembayaran.setText(metodePembayaran);
                break;
        }
        
        // Set click listener
        holder.itemView.setOnClickListener(v -> listener.onDonasiClick(donasi));
    }

    @Override
    public int getItemCount() {
        return listDonasi.size();
    }

    private String formatCurrency(double amount) {
        DecimalFormat formatter = new DecimalFormat("Rp #,###");
        return formatter.format(amount);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public final TextView tvKampanyeNama;
        public final TextView tvJumlah;
        public final TextView tvTanggal;
        public final TextView tvStatus;
        public final TextView tvMetodePembayaran;

        public ViewHolder(View view) {
            super(view);
            tvKampanyeNama = view.findViewById(R.id.tvKampanyeNama);
            tvJumlah = view.findViewById(R.id.tvJumlah);
            tvTanggal = view.findViewById(R.id.tvTanggal);
            tvStatus = view.findViewById(R.id.tvStatus);
            tvMetodePembayaran = view.findViewById(R.id.tvMetodePembayaran);
        }
    }
}
