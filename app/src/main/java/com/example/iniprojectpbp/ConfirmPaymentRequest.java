package com.example.iniprojectpbp;

public class ConfirmPaymentRequest {
    private String order_id;
    private String payment_proof;
    
    public ConfirmPaymentRequest(String order_id, String payment_proof) {
        this.order_id = order_id;
        this.payment_proof = payment_proof;
    }
    
    public String getOrder_id() { return order_id; }
    public void setOrder_id(String order_id) { this.order_id = order_id; }
    
    public String getPayment_proof() { return payment_proof; }
    public void setPayment_proof(String payment_proof) { this.payment_proof = payment_proof; }
}
