package com.example.iniprojectpbp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileActivity extends AppCompatActivity {
    
    private TextView tvName, tvEmail, tvPhone, tvTotalDonasi;
    private SharedPreferences sharedPreferences;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        
        // Check authentication
        sharedPreferences = getSharedPreferences("auth", MODE_PRIVATE);
        if (!sharedPreferences.contains("token")) {
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
            return;
        }
        
        initViews();
        loadUserData();
        loadDonationTotal();
    }
    
    private void initViews() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Profil");
        
        tvName = findViewById(R.id.tvName);
        tvEmail = findViewById(R.id.tvEmail);
        tvPhone = findViewById(R.id.tvPhone);
        tvTotalDonasi = findViewById(R.id.tvTotalDonasi);
        
        // Set user data from shared preferences
        tvName.setText(sharedPreferences.getString("user_name", ""));
        tvEmail.setText(sharedPreferences.getString("user_email", ""));
    }
    
    private void loadUserData() {
        // Load detailed user data from API
        String token = sharedPreferences.getString("token", "");
        if (token.isEmpty()) return;
        
        ApiService apiService = ApiClient.getApiService();
        Call<UserResponse> call = apiService.getMe("Bearer " + token);
        
        call.enqueue(new Callback<UserResponse>() {
            @Override
            public void onResponse(Call<UserResponse> call, Response<UserResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    UserResponse userResponse = response.body();
                    if (userResponse.isSuccess()) {
                        User user = userResponse.getUser();
                        tvName.setText(user.getName());
                        tvEmail.setText(user.getEmail());
                        tvPhone.setText(user.getPhone() != null ? user.getPhone() : "Belum diisi");
                    }
                }
            }
            
            @Override
            public void onFailure(Call<UserResponse> call, Throwable t) {
                // Silent fail - use cached data
            }
        });
    }
    
    private void loadDonationTotal() {
        String token = sharedPreferences.getString("token", "");
        if (token.isEmpty()) return;
        
        ApiService apiService = ApiClient.getApiService();
        Call<SaldoResponse> call = apiService.getUserSaldo("Bearer " + token);
        
        call.enqueue(new Callback<SaldoResponse>() {
            @Override
            public void onResponse(Call<SaldoResponse> call, Response<SaldoResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    SaldoResponse saldoResponse = response.body();
                    if (saldoResponse.isSuccess()) {
                        double saldo = saldoResponse.getSaldo();
                        tvTotalDonasi.setText(formatCurrency(saldo));
                    }
                }
            }
            
            @Override
            public void onFailure(Call<SaldoResponse> call, Throwable t) {
                tvTotalDonasi.setText("Rp 0");
            }
        });
    }
    
    private String formatCurrency(double amount) {
        java.text.DecimalFormat formatter = new java.text.DecimalFormat("Rp #,###");
        return formatter.format(amount);
    }
    
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.profile_menu, menu);
        return true;
    }
    
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == android.R.id.home) {
            finish();
            return true;
        } else if (itemId == R.id.action_logout) {
            performLogout();
            return true;
        } else if (itemId == R.id.action_edit_profile) {
            // TODO: Implement edit profile activity
            Toast.makeText(this, "Edit profile akan segera tersedia", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    
    private void performLogout() {
        String token = sharedPreferences.getString("token", "");
        if (token.isEmpty()) return;
        
        ApiService apiService = ApiClient.getApiService();
        Call<LogoutResponse> call = apiService.logout("Bearer " + token);
        
        call.enqueue(new Callback<LogoutResponse>() {
            @Override
            public void onResponse(Call<LogoutResponse> call, Response<LogoutResponse> response) {
                // Clear local data regardless of API response
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.clear();
                editor.apply();
                
                Toast.makeText(ProfileActivity.this, "Logout berhasil", Toast.LENGTH_SHORT).show();
                
                Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
            
            @Override
            public void onFailure(Call<LogoutResponse> call, Throwable t) {
                // Clear local data even if API call fails
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.clear();
                editor.apply();
                
                Toast.makeText(ProfileActivity.this, "Logout berhasil", Toast.LENGTH_SHORT).show();
                
                Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}
