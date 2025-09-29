package com.example.iniprojectpbp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.DecimalFormat;

public class DetailDonasiActivity extends AppCompatActivity {
    
    private TextView tvKampanyeNama, tvJumlah, tvPesan, tvTanggal, tvMetodePembayaran, tvStatus, tvOrderId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_donasi);
        
        // Inisialisasi view
        tvKampanyeNama = findViewById(R.id.tvKampanyeNama);
        tvJumlah = findViewById(R.id.tvJumlah);
        tvPesan = findViewById(R.id.tvPesan);
        tvTanggal = findViewById(R.id.tvTanggal);
        tvMetodePembayaran = findViewById(R.id.tvMetodePembayaran);
        tvStatus = findViewById(R.id.tvStatus);
        tvOrderId = findViewById(R.id.tvOrderId);
        
        // Ambil data donasi dari intent
        Donasi donasi = (Donasi) getIntent().getSerializableExtra("donasi");
        
        if (donasi != null) {
            displayDonasiDetails(donasi);
        }
    }
    
    private void displayDonasiDetails(Donasi donasi) {
        tvKampanyeNama.setText(donasi.getKampanyeNama());
        tvJumlah.setText(formatCurrency(donasi.getJumlah()));
        tvPesan.setText(donasi.getPesan().isEmpty() ? "-" : donasi.getPesan());
        tvTanggal.setText(donasi.getTanggal());
        tvOrderId.setText(donasi.getOrderId());
        
        // Set metode pembayaran
        String metodePembayaran = donasi.getMetodePembayaran();
        switch (metodePembayaran) {
            case "bank_transfer":
                tvMetodePembayaran.setText("Bank Transfer");
                break;
            case "ewallet":
                tvMetodePembayaran.setText("E-Wallet");
                break;
            case "qris":
                tvMetodePembayaran.setText("QRIS");
                break;
            default:
                tvMetodePembayaran.setText(metodePembayaran);
                break;
        }
        
        // Set status dengan warna
        String status = donasi.getStatus();
        tvStatus.setText(status.toUpperCase());
        
        int statusColor;
        switch (status.toLowerCase()) {
            case "success":
                statusColor = getResources().getColor(R.color.success_color);
                break;
            case "pending":
                statusColor = getResources().getColor(R.color.warning_color);
                break;
            case "failed":
                statusColor = getResources().getColor(R.color.error_color);
                break;
            default:
                statusColor = getResources().getColor(R.color.text_secondary);
                break;
        }
        tvStatus.setTextColor(statusColor);
    }
    
    private String formatCurrency(double amount) {
        DecimalFormat formatter = new DecimalFormat("Rp #,###");
        return formatter.format(amount);
    }
}
