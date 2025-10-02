package com.example.iniprojectpbp;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiService {
    
    // Kampanye endpoints
    @GET("api/kampanye")
    Call<List<Kampanye>> getKampanyeList();
    
    @GET("api/kampanye/{id}")
    Call<Kampanye> getKampanyeDetail(@Path("id") String id);
    
    // Authentication endpoints
    @POST("api/auth/register")
    Call<RegisterResponse> register(@Body RegisterRequest request);
    
    @POST("api/auth/login")
    Call<LoginResponse> login(@Body LoginRequest request);
    
    @POST("api/auth/logout")
    Call<LogoutResponse> logout(@Header("Authorization") String token);
    
    @GET("api/auth/me")
    Call<UserResponse> getMe(@Header("Authorization") String token);

    // Donasi endpoints
    @GET("api/donasi/riwayat")
    Call<List<Donasi>> getRiwayatDonasi(@Header("Authorization") String token);

    @POST("api/donasi/create")
    Call<DonasiResponse> createDonasi(   // <-- diganti ke DonasiResponse
                                         @Header("Authorization") String token,
                                         @Body DonasiRequest request
    );

    @GET("api/donasi/status/{orderId}")
    Call<DonasiStatusResponse> getDonasiStatus(
            @Header("Authorization") String token,
            @Path("orderId") String orderId
    );

    @POST("api/donasi/confirm-payment")
    Call<DonasiStatusResponse> confirmPayment(
            @Header("Authorization") String token,
            @Body ConfirmPaymentRequest request
    );

    // User endpoints
    @GET("api/user/saldo")
    Call<SaldoResponse> getUserSaldo(@Header("Authorization") String token);
}

