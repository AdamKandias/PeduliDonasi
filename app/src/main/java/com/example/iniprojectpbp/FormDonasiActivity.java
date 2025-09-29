package com.example.iniprojectpbp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FormDonasiActivity extends AppCompatActivity {
    
    private TextView tvBencanaInfo;
    private EditText etJumlah, etPesan;
    private RadioGroup rgMetodePembayaran;
    private RadioButton rbBankTransfer, rbEWallet, rbQRIS;
    private Button btnLanjutkan;
    private ProgressBar progressBar;
    
    private String bencanaId, bencanaNama;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_donasi);
        
        // Check authentication
        sharedPreferences = getSharedPreferences("auth", MODE_PRIVATE);
        if (!sharedPreferences.contains("token")) {
            Intent intent = new Intent(FormDonasiActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
            return;
        }
        
        // Inisialisasi view
        initViews();
        
        // Ambil data dari intent
        bencanaId = getIntent().getStringExtra("bencana_id");
        bencanaNama = getIntent().getStringExtra("bencana_nama");
        
        if (bencanaNama != null) {
            tvBencanaInfo.setText("Donasi untuk: " + bencanaNama);
        }
        
        btnLanjutkan.setOnClickListener(v -> processDonation());
    }
    
    private void initViews() {
        tvBencanaInfo = findViewById(R.id.tvBencanaInfo);
        etJumlah = findViewById(R.id.etJumlah);
        etPesan = findViewById(R.id.etPesan);
        rgMetodePembayaran = findViewById(R.id.rgMetodePembayaran);
        rbBankTransfer = findViewById(R.id.rbBankTransfer);
        rbEWallet = findViewById(R.id.rbEWallet);
        rbQRIS = findViewById(R.id.rbQRIS);
        btnLanjutkan = findViewById(R.id.btnLanjutkan);
        progressBar = findViewById(R.id.progressBar);
        
        // Set default metode pembayaran
        rbBankTransfer.setChecked(true);
    }
    
    private void processDonation() {
        String jumlahText = etJumlah.getText().toString().trim();
        String pesan = etPesan.getText().toString().trim();
        
        if (jumlahText.isEmpty()) {
            etJumlah.setError("Masukkan jumlah donasi");
            return;
        }
        
        double jumlah = Double.parseDouble(jumlahText);
        if (jumlah < 10000) {
            etJumlah.setError("Minimum donasi Rp 10.000");
            return;
        }
        
        // Tampilkan loading
        progressBar.setVisibility(View.VISIBLE);
        btnLanjutkan.setEnabled(false);
        
        // Simulasi proses pembayaran
        simulatePaymentProcess(jumlah, pesan);
    }
    
    private String getSelectedPaymentMethod() {
        int selectedId = rgMetodePembayaran.getCheckedRadioButtonId();
        if (selectedId == R.id.rbBankTransfer) {
            return "Bank Transfer";
        } else if (selectedId == R.id.rbEWallet) {
            return "E-Wallet";
        } else if (selectedId == R.id.rbQRIS) {
            return "QRIS";
        }
        return "Bank Transfer";
    }
    
    private void simulatePaymentProcess(double jumlah, String pesan) {
        // Create donation request
        DonasiRequest donasiRequest = new DonasiRequest(
            "1", // kampanye_id - using dummy for now
            "user_id", // user_id - will be handled by backend
            jumlah,
            pesan,
            getSelectedPaymentMethod()
        );
        
        String token = sharedPreferences.getString("token", "");
        if (token.isEmpty()) {
            Toast.makeText(this, "Token tidak ditemukan", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Call API to create donation
        ApiService apiService = ApiClient.getApiService();
        Call<DonasiResponse> call = apiService.createDonasi("Bearer " + token, donasiRequest);
        
        call.enqueue(new Callback<DonasiResponse>() {
            @Override
            public void onResponse(Call<DonasiResponse> call, Response<DonasiResponse> response) {
                progressBar.setVisibility(View.GONE);
                btnLanjutkan.setEnabled(true);

                if (response.isSuccessful() && response.body() != null) {
                    DonasiResponse donasiResponse = response.body();
                    if (donasiResponse.isSuccess()) {
                        showSuccessDialog(jumlah, pesan, donasiResponse.getOrderId(), donasiResponse.getPaymentInstructions());
                    } else {
                        Toast.makeText(FormDonasiActivity.this, donasiResponse.getMessage(), Toast.LENGTH_SHORT).show();
                        Log.e("FormDonasi", "API responded but success=false: " + donasiResponse.getMessage());
                    }
                } else {
                    String errorBody = "";
                    try {
                        if (response.errorBody() != null) {
                            errorBody = response.errorBody().string();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    Toast.makeText(FormDonasiActivity.this, "Gagal membuat donasi", Toast.LENGTH_SHORT).show();
                    Log.e("FormDonasi", "Response not successful. Code: " + response.code() + ", message: " + response.message() + ", errorBody: " + errorBody);
                }
            }

            @Override
            public void onFailure(Call<DonasiResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                btnLanjutkan.setEnabled(true);
                Toast.makeText(FormDonasiActivity.this, "Koneksi gagal", Toast.LENGTH_SHORT).show();
            }
        });
    }
    
    private void showSuccessDialog(double jumlah, String pesan, String orderId, Object paymentInstructions) {
        String metodePembayaran = getSelectedPaymentMethod();
        
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle("Donasi Berhasil Dibuat!")
                .setMessage("Terima kasih atas donasi Anda!\n\n" +
                        "Jumlah: Rp " + formatCurrency(jumlah) + "\n" +
                        "Metode: " + metodePembayaran + "\n" +
                        "Order ID: " + orderId + "\n" +
                        "Pesan: " + (pesan.isEmpty() ? "-" : pesan) + "\n\n" +
                        "Silakan lakukan pembayaran sesuai instruksi yang diberikan.")
                .setPositiveButton("OK", (dialog, which) -> {
                    // Kembali ke halaman sebelumnya
                    finish();
                })
                .setCancelable(false)
                .show();
    }
    
    private String formatCurrency(double amount) {
        java.text.DecimalFormat formatter = new java.text.DecimalFormat("#,###");
        return formatter.format(amount);
    }
}