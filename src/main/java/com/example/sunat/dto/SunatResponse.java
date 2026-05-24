package com.example.sunat.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SunatResponse {

    private boolean success;
    private String message;
    private String cdrFileB64;
    private String errorXml;
    private String ticket;
    private String cdrCode;
    private String cdrMessage;
    private java.util.List<String> cdrNotes;
    private String code;
    private String string;
    private String detail;
    private String xml;

    public SunatResponse() {
    }

    public SunatResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getCdrFileB64() {
        return cdrFileB64;
    }

    public void setCdrFileB64(String cdrFileB64) {
        this.cdrFileB64 = cdrFileB64;
    }

    public String getErrorXml() {
        return errorXml;
    }

    public void setErrorXml(String errorXml) {
        this.errorXml = errorXml;
    }

    public String getTicket() {
        return ticket;
    }

    public void setTicket(String ticket) {
        this.ticket = ticket;
    }

    public String getCdrCode() {
        return cdrCode;
    }

    public void setCdrCode(String cdrCode) {
        this.cdrCode = cdrCode;
    }

    public String getCdrMessage() {
        return cdrMessage;
    }

    public void setCdrMessage(String cdrMessage) {
        this.cdrMessage = cdrMessage;
    }

    public java.util.List<String> getCdrNotes() {
        return cdrNotes;
    }

    public void setCdrNotes(java.util.List<String> cdrNotes) {
        this.cdrNotes = cdrNotes;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getString() {
        return string;
    }

    public void setString(String string) {
        this.string = string;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public String getXml() {
        return xml;
    }

    public void setXml(String xml) {
        this.xml = xml;
    }
}
