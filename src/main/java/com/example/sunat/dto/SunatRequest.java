package com.example.sunat.dto;

public class SunatRequest {

    private String fileName;
    private String contentFileB64;
    private String username;
    private String password;

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getContentFileB64() {
        return contentFileB64;
    }

    public void setContentFileB64(String contentFileB64) {
        this.contentFileB64 = contentFileB64;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
