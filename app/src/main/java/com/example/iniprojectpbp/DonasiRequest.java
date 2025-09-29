package com.example.iniprojectpbp;

public class DonasiRequest {
    public String kampanyeId;
    public String userId;
    public double jumlah;
    public String pesan;
    public String metodePembayaran;
    
    public DonasiRequest(String kampanyeId, String userId, double jumlah, String pesan, String metodePembayaran) {
        this.kampanyeId = kampanyeId;
        this.userId = userId;
        this.jumlah = jumlah;
        this.pesan = pesan;
        this.metodePembayaran = metodePembayaran;
    }
    
    // Getters and Setters
    public String getKampanyeId() { return kampanyeId; }
    public void setKampanyeId(String kampanyeId) { this.kampanyeId = kampanyeId; }
    
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    
    public double getJumlah() { return jumlah; }
    public void setJumlah(double jumlah) { this.jumlah = jumlah; }
    
    public String getPesan() { return pesan; }
    public void setPesan(String pesan) { this.pesan = pesan; }
    
    public String getMetodePembayaran() { return metodePembayaran; }
    public void setMetodePembayaran(String metodePembayaran) { this.metodePembayaran = metodePembayaran; }
}
