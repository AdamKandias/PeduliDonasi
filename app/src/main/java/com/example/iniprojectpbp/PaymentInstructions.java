package com.example.iniprojectpbp;

import java.util.List;

public class PaymentInstructions {
    private String method;
    private List<String> instructions;

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public List<String> getInstructions() {
        return instructions;
    }

    public void setInstructions(List<String> instructions) {
        this.instructions = instructions;
    }
}
