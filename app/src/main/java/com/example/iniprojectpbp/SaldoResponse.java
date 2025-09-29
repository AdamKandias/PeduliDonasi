package com.example.iniprojectpbp;

public class SaldoResponse {
    public boolean success;
    public double saldo;
    
    public boolean isSuccess() { return success; }
    public double getSaldo() { return saldo; }
    
    // Setters
    public void setSuccess(boolean success) { this.success = success; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
}
