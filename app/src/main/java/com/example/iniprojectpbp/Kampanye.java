package com.example.iniprojectpbp;

public class Kampanye {
    private String id;
    private String nama;
    private String deskripsi;
    private String lokasi;
    private String bencanaId;
    private String bencanaNama;
    private double targetDana;
    private double danaTerkumpul;
    private String status;
    private String tanggalMulai;
    private String tanggalSelesai;
    private String gambarUrl;

    // Constructor
    public Kampanye(String id, String nama, String deskripsi, String lokasi, String bencanaId, 
                   String bencanaNama, double targetDana, double danaTerkumpul, String status, 
                   String tanggalMulai, String tanggalSelesai, String gambarUrl) {
        this.id = id;
        this.nama = nama;
        this.deskripsi = deskripsi;
        this.lokasi = lokasi;
        this.bencanaId = bencanaId;
        this.bencanaNama = bencanaNama;
        this.targetDana = targetDana;
        this.danaTerkumpul = danaTerkumpul;
        this.status = status;
        this.tanggalMulai = tanggalMulai;
        this.tanggalSelesai = tanggalSelesai;
        this.gambarUrl = gambarUrl;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }

    public String getLokasi() { return lokasi; }
    public void setLokasi(String lokasi) { this.lokasi = lokasi; }

    public String getBencanaId() { return bencanaId; }
    public void setBencanaId(String bencanaId) { this.bencanaId = bencanaId; }

    public String getBencanaNama() { return bencanaNama; }
    public void setBencanaNama(String bencanaNama) { this.bencanaNama = bencanaNama; }

    public double getTargetDana() { return targetDana; }
    public void setTargetDana(double targetDana) { this.targetDana = targetDana; }

    public double getDanaTerkumpul() { return danaTerkumpul; }
    public void setDanaTerkumpul(double danaTerkumpul) { this.danaTerkumpul = danaTerkumpul; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getTanggalMulai() { return tanggalMulai; }
    public void setTanggalMulai(String tanggalMulai) { this.tanggalMulai = tanggalMulai; }

    public String getTanggalSelesai() { return tanggalSelesai; }
    public void setTanggalSelesai(String tanggalSelesai) { this.tanggalSelesai = tanggalSelesai; }

    public String getGambarUrl() { return gambarUrl; }
    public void setGambarUrl(String gambarUrl) { this.gambarUrl = gambarUrl; }

    public double getProgressPercentage() {
        if (targetDana == 0) return 0;
        return (danaTerkumpul / targetDana) * 100;
    }
}
