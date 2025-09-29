package com.example.iniprojectpbp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RiwayatDonasiActivity extends AppCompatActivity {
    
    private RecyclerView rvRiwayatDonasi;
    private ProgressBar progressBar;
    private TextView tvEmpty;
    private RiwayatDonasiAdapter adapter;
    private String userId = "user123"; // Dummy user ID
    
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_riwayat_donasi);
        
        // Inisialisasi view
        rvRiwayatDonasi = findViewById(R.id.rvRiwayatDonasi);
        progressBar = findViewById(R.id.progressBar);
        tvEmpty = findViewById(R.id.tvEmpty);
        
        // Setup RecyclerView
        rvRiwayatDonasi.setLayoutManager(new LinearLayoutManager(this));
        
        // Load data riwayat donasi
        loadRiwayatDonasi();
    }
    
    private void loadRiwayatDonasi() {
        progressBar.setVisibility(View.VISIBLE);
        tvEmpty.setVisibility(View.GONE);
        
        executor.execute(() -> {
            try {
                // Simulasi API call - dalam implementasi nyata, gunakan Retrofit
                List<Donasi> riwayatDonasi = getDummyRiwayatDonasi();
                
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    
                    if (riwayatDonasi.isEmpty()) {
                        tvEmpty.setVisibility(View.VISIBLE);
                    } else {
                        adapter = new RiwayatDonasiAdapter(riwayatDonasi, this::onDonasiItemClick);
                        rvRiwayatDonasi.setAdapter(adapter);
                    }
                });
                
            } catch (Exception e) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(this, "Gagal memuat riwayat donasi", Toast.LENGTH_SHORT).show();
                });
            }
        });
    }
    
    private List<Donasi> getDummyRiwayatDonasi() {
        List<Donasi> list = new ArrayList<>();
        
        list.add(new Donasi(
            "1", "kampanye1", "Bantuan Gempa Jakarta",
            userId, "Donatur Peduli", 100000, "Semoga bermanfaat",
            "bank_transfer", "success", "2024-01-15 14:30", "order_001"
        ));
        
        list.add(new Donasi(
            "2", "kampanye2", "Bantuan Banjir Bandung",
            userId, "Donatur Peduli", 250000, "Turut berduka",
            "ewallet", "success", "2024-01-14 10:15", "order_002"
        ));
        
        list.add(new Donasi(
            "3", "kampanye3", "Bantuan Longsor Bogor",
            userId, "Donatur Peduli", 50000, "Semoga lekas pulih",
            "qris", "pending", "2024-01-13 16:45", "order_003"
        ));
        
        list.add(new Donasi(
            "4", "kampanye4", "Bantuan Kebakaran Surabaya",
            userId, "Donatur Peduli", 150000, "Semoga diberikan kekuatan",
            "bank_transfer", "success", "2024-01-12 09:20", "order_004"
        ));
        
        return list;
    }
    
    private void onDonasiItemClick(Donasi donasi) {
        // Tampilkan detail donasi
        Intent intent = new Intent(this, DetailDonasiActivity.class);
        intent.putExtra("donasi", donasi);
        startActivity(intent);
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
