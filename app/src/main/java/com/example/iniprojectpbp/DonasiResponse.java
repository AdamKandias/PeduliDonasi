package com.example.iniprojectpbp;

public class DonasiResponse {
    public boolean success;
    public String message;
    public String orderId;
    public String token;
    public Donasi data;
    public Object paymentInstructions;
    
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public String getOrderId() { return orderId; }
    public String getToken() { return token; }
    public Donasi getData() { return data; }
    public Object getPaymentInstructions() { return paymentInstructions; }
    
    // Setters
    public void setSuccess(boolean success) { this.success = success; }
    public void setMessage(String message) { this.message = message; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public void setToken(String token) { this.token = token; }
    public void setData(Donasi data) { this.data = data; }
    public void setPaymentInstructions(Object paymentInstructions) { this.paymentInstructions = paymentInstructions; }
}
