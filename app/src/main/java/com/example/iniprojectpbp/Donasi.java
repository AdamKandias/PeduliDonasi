package com.example.iniprojectpbp;

import java.io.Serializable;

public class Donasi implements Serializable {
    private String id;
    private String kampanyeId;
    private String kampanyeNama;
    private String userId;
    private String userName;
    private double jumlah;
    private String pesan;
    private String metodePembayaran;
    private String status;
    private String tanggal;
    private String orderId;

    // Constructor
    public Donasi(String id, String kampanyeId, String kampanyeNama, String userId, String userName, 
                  double jumlah, String pesan, String metodePembayaran, String status, String tanggal, String orderId) {
        this.id = id;
        this.kampanyeId = kampanyeId;
        this.kampanyeNama = kampanyeNama;
        this.userId = userId;
        this.userName = userName;
        this.jumlah = jumlah;
        this.pesan = pesan;
        this.metodePembayaran = metodePembayaran;
        this.status = status;
        this.tanggal = tanggal;
        this.orderId = orderId;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getKampanyeId() { return kampanyeId; }
    public void setKampanyeId(String kampanyeId) { this.kampanyeId = kampanyeId; }

    public String getKampanyeNama() { return kampanyeNama; }
    public void setKampanyeNama(String kampanyeNama) { this.kampanyeNama = kampanyeNama; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public double getJumlah() { return jumlah; }
    public void setJumlah(double jumlah) { this.jumlah = jumlah; }

    public String getPesan() { return pesan; }
    public void setPesan(String pesan) { this.pesan = pesan; }

    public String getMetodePembayaran() { return metodePembayaran; }
    public void setMetodePembayaran(String metodePembayaran) { this.metodePembayaran = metodePembayaran; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getTanggal() { return tanggal; }
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
}
