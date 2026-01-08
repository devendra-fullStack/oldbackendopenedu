package com.example.OpenEducation.model.dto;

public class LoginResponseJwt {
    private String jwt;

    public LoginResponseJwt(String jwt) {
        this.jwt = jwt;
    }

    public String getJwt() {
        return jwt;
    }
    public void setJwt(String jwt){
        this.jwt=jwt;
    }
}
