package com.example.iniprojectpbp;

import com.google.gson.annotations.SerializedName;

public class DonasiResponse {

    @SerializedName("success")
    private boolean success;

    @SerializedName("message")
    private String message;

    @SerializedName("snap_token")
    private String snapToken;

    // Getters for all fields

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getSnapToken() {
        return snapToken;
    }

    // You can also add setters if needed, but for a response object, getters are usually sufficient.

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setSnapToken(String snapToken) {
        this.snapToken = snapToken;
    }
}
