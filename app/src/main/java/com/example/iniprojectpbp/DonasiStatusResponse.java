package com.example.iniprojectpbp;

public class DonasiStatusResponse {
    public boolean success;
    public String status;
    public Donasi data;
    
    public boolean isSuccess() { return success; }
    public String getStatus() { return status; }
    public Donasi getData() { return data; }
    
    // Setters
    public void setSuccess(boolean success) { this.success = success; }
    public void setStatus(String status) { this.status = status; }
    public void setData(Donasi data) { this.data = data; }
}
