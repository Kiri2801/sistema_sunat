package com.example.sunat.dto;

public class SunatConsultRequest {

    private String rucComprobante;
    private String tipoComprobante;
    private String serieComprobante;
    private String numeroComprobante;
    private String username;
    private String password;

    public String getRucComprobante() {
        return rucComprobante;
    }

    public void setRucComprobante(String rucComprobante) {
        this.rucComprobante = rucComprobante;
    }

    public String getTipoComprobante() {
        return tipoComprobante;
    }

    public void setTipoComprobante(String tipoComprobante) {
        this.tipoComprobante = tipoComprobante;
    }

    public String getSerieComprobante() {
        return serieComprobante;
    }

    public void setSerieComprobante(String serieComprobante) {
        this.serieComprobante = serieComprobante;
    }

    public String getNumeroComprobante() {
        return numeroComprobante;
    }

    public void setNumeroComprobante(String numeroComprobante) {
        this.numeroComprobante = numeroComprobante;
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
