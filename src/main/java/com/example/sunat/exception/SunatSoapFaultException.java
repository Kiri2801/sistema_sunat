package com.example.sunat.exception;

import org.springframework.ws.soap.SoapFault;

public class SunatSoapFaultException extends RuntimeException {

    private final String rawXml;
    private final String faultCode;
    private final String faultString;

    public SunatSoapFaultException(String rawXml, SoapFault soapFault) {
        super(soapFault != null ? soapFault.getFaultStringOrReason() : "SOAP Fault Error");
        this.rawXml = rawXml;
        if (soapFault != null) {
            this.faultCode = soapFault.getFaultCode() != null ? soapFault.getFaultCode().toString() : null;
            this.faultString = soapFault.getFaultStringOrReason();
        } else {
            this.faultCode = null;
            this.faultString = "Unknown SOAP Fault";
        }
    }

    public String getRawXml() {
        return rawXml;
    }

    public String getFaultCode() {
        return faultCode;
    }

    public String getFaultString() {
        return faultString;
    }

    public String getCode() {
        if (faultCode == null) return null;
        String cleanCode = faultCode;
        if (cleanCode.contains("}")) {
            cleanCode = cleanCode.substring(cleanCode.indexOf("}") + 1);
        }
        if (cleanCode.contains(":")) {
            cleanCode = cleanCode.substring(cleanCode.indexOf(":") + 1);
        }
        if ("Client".equalsIgnoreCase(cleanCode) || "Server".equalsIgnoreCase(cleanCode)) {
            if (faultString != null && faultString.matches("\\d+")) {
                return faultString;
            }
        }
        return cleanCode;
    }

    public String getDetailMessage() {
        return extractDetailMessage(rawXml);
    }

    public String getFormattedMessage() {
        StringBuilder sb = new StringBuilder();
        String code = getCode();
        if (code != null) {
            sb.append(code);
        } else {
            sb.append("SOAP-ERROR");
        }
        
        if (faultString != null) {
            sb.append(" - ").append(faultString);
        }
        
        String detailMessage = getDetailMessage();
        if (detailMessage != null && !detailMessage.isEmpty()) {
            sb.append(" - ").append(detailMessage);
        }
        
        return sb.toString();
    }

    private String extractDetailMessage(String xml) {
        if (xml == null) return null;
        
        // 1. Try to find <message>...</message>
        java.util.regex.Pattern msgPattern = java.util.regex.Pattern.compile("<message[^>]*>(.*?)</message>", java.util.regex.Pattern.DOTALL);
        java.util.regex.Matcher msgMatcher = msgPattern.matcher(xml);
        if (msgMatcher.find()) {
            return msgMatcher.group(1).trim();
        }
        
        // 2. Fallback to <detail>...</detail>
        java.util.regex.Pattern detailPattern = java.util.regex.Pattern.compile("<detail[^>]*>(.*?)</detail>", java.util.regex.Pattern.DOTALL);
        java.util.regex.Matcher detailMatcher = detailPattern.matcher(xml);
        if (detailMatcher.find()) {
            String detailContent = detailMatcher.group(1).trim();
            // strip any remaining XML tags
            return detailContent.replaceAll("<[^>]+>", "").trim();
        }
        
        return null;
    }
}

