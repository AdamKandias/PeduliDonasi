package com.example.iniprojectpbp;

public class LoginResponse {
    private boolean success;
    private String message;
    private LoginData data;
    
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public LoginData getData() { return data; }
    
    public static class LoginData {
        private User user;
        private String token;
        private String token_type;
        
        public User getUser() { return user; }
        public String getToken() { return token; }
        public String getToken_type() { return token_type; }
    }
    
    public User getUser() {
        return data != null ? data.getUser() : null;
    }
    
    public String getToken() {
        return data != null ? data.getToken() : null;
    }
}
