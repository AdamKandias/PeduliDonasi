package com.example.iniprojectpbp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DetailBencanaActivity extends AppCompatActivity {
    
    private TextView tvTanggal, tvJam, tvMagnitude, tvWilayah, tvKedalaman, tvKoordinat;
    private TextView tvKampanyeCount, tvTotalDonasi;
    private Button btnDonasi;
    private Gempa gempa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_bencana);
        
        // Inisialisasi view
        tvTanggal = findViewById(R.id.tvTanggal);
        tvJam = findViewById(R.id.tvJam);
        tvMagnitude = findViewById(R.id.tvMagnitude);
        tvWilayah = findViewById(R.id.tvWilayah);
        tvKedalaman = findViewById(R.id.tvKedalaman);
        tvKoordinat = findViewById(R.id.tvKoordinat);
        tvKampanyeCount = findViewById(R.id.tvKampanyeCount);
        tvTotalDonasi = findViewById(R.id.tvTotalDonasi);
        btnDonasi = findViewById(R.id.btnDonasi);
        
        // Ambil data gempa dari intent
        gempa = (Gempa) getIntent().getSerializableExtra("gempa");
        
        if (gempa != null) {
            displayGempaDetails();
        }
        
        btnDonasi.setOnClickListener(v -> {
            // Pindah ke halaman formulir donasi
            Intent intent = new Intent(DetailBencanaActivity.this, FormDonasiActivity.class);
            intent.putExtra("bencana_id", gempa.getWilayah()); // Menggunakan wilayah sebagai ID bencana
            intent.putExtra("bencana_nama", "Gempa " + gempa.getMagnitude() + " di " + gempa.getWilayah());
            startActivity(intent);
        });
    }
    
    private void displayGempaDetails() {
        tvTanggal.setText(gempa.getTanggal());
        tvJam.setText(gempa.getJam());
        tvMagnitude.setText("M " + gempa.getMagnitude());
        tvWilayah.setText(gempa.getWilayah());
        tvKedalaman.setText(gempa.getKedalaman());
        tvKoordinat.setText(gempa.getLintang() + ", " + gempa.getBujur());
        
        // Data dummy untuk kampanye dan donasi
        tvKampanyeCount.setText("3 Kampanye Aktif");
        tvTotalDonasi.setText("Rp 25.000.000");
    }
}
