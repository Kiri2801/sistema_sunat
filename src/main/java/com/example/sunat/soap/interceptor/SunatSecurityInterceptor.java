package com.example.sunat.soap.interceptor;

import org.springframework.ws.client.support.interceptor.ClientInterceptor;
import org.springframework.ws.context.MessageContext;
import org.springframework.ws.soap.SoapMessage;
import org.springframework.ws.soap.saaj.SaajSoapMessage;

import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPHeader;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import javax.xml.namespace.QName;
import com.example.sunat.exception.SunatSoapFaultException;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;

public class SunatSecurityInterceptor implements ClientInterceptor {

    private final String defaultUsername;
    private final String defaultPassword;

    public SunatSecurityInterceptor(String defaultUsername, String defaultPassword) {
        this.defaultUsername = defaultUsername;
        this.defaultPassword = defaultPassword;
    }

    @Override
    public boolean handleRequest(MessageContext messageContext) {
        SoapMessage soapMessage = (SoapMessage) messageContext.getRequest();
        
        try {
            // We use SAAJ (SOAP with Attachments API for Java) to modify headers
            SOAPMessage saajMessage = ((SaajSoapMessage) soapMessage).getSaajMessage();
            SOAPPart soapPart = saajMessage.getSOAPPart();
            SOAPEnvelope envelope = soapPart.getEnvelope();
            SOAPHeader header = envelope.getHeader();
            if (header == null) {
                header = envelope.addHeader();
            }

            // Determine credentials (check context first, fallback to defaults)
            String username = defaultUsername;
            String password = defaultPassword;
            SunatSecurityContext.Credentials creds = SunatSecurityContext.getCredentials();
            if (creds != null && creds.getUsername() != null && !creds.getUsername().trim().isEmpty()) {
                username = creds.getUsername();
                password = creds.getPassword();
            }

            // Create WS-Security structure
            SOAPElement security = header.addChildElement("Security", "wsse", 
                    "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd");
            security.addAttribute(new QName("xmlns:wsu"), 
                    "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd");

            SOAPElement usernameToken = security.addChildElement("UsernameToken", "wsse");
            usernameToken.addAttribute(new QName("wsu:Id"), "UsernameToken-1");

            SOAPElement usernameEl = usernameToken.addChildElement("Username", "wsse");
            usernameEl.setValue(username);

            SOAPElement passwordEl = usernameToken.addChildElement("Password", "wsse");
            passwordEl.addAttribute(new QName("Type"), 
                    "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText");
            passwordEl.setValue(password);

        } catch (SOAPException e) {
            throw new RuntimeException("Error adding WS-Security header to SOAP request", e);
        }

        return true;
    }

    @Override
    public boolean handleResponse(MessageContext messageContext) {
        return checkAndThrowFault(messageContext);
    }

    @Override
    public boolean handleFault(MessageContext messageContext) {
        return checkAndThrowFault(messageContext);
    }

    private boolean checkAndThrowFault(MessageContext messageContext) {
        if (messageContext.getResponse() instanceof SoapMessage) {
            SoapMessage soapMessage = (SoapMessage) messageContext.getResponse();
            if (soapMessage.getSoapBody() != null && soapMessage.getSoapBody().hasFault()) {
                try {
                    ByteArrayOutputStream out = new ByteArrayOutputStream();
                    soapMessage.writeTo(out);
                    String rawFaultXml = out.toString(StandardCharsets.UTF_8.name());
                    
                    org.springframework.ws.soap.SoapFault soapFault = soapMessage.getSoapBody().getFault();
                    throw new SunatSoapFaultException(rawFaultXml, soapFault);
                } catch (Exception e) {
                    if (e instanceof SunatSoapFaultException) {
                        throw (SunatSoapFaultException) e;
                    }
                    throw new RuntimeException("Error processing SOAP Fault response", e);
                }
            }
        }
        return true;
    }

    @Override
    public void afterCompletion(MessageContext messageContext, Exception ex) {
    }
}
