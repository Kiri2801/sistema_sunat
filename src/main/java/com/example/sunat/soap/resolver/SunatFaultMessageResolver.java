package com.example.sunat.soap.resolver;

import com.example.sunat.exception.SunatSoapFaultException;
import org.springframework.ws.WebServiceMessage;
import org.springframework.ws.client.core.FaultMessageResolver;
import org.springframework.ws.soap.SoapFault;
import org.springframework.ws.soap.SoapMessage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class SunatFaultMessageResolver implements FaultMessageResolver {

    @Override
    public void resolveFault(WebServiceMessage message) throws IOException {
        if (message instanceof SoapMessage) {
            SoapMessage soapMessage = (SoapMessage) message;
            
            // Capture the raw SOAP Fault XML
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            soapMessage.writeTo(out);
            String rawFaultXml = out.toString(StandardCharsets.UTF_8.name());
            
            // Extract the SoapFault object
            SoapFault soapFault = null;
            if (soapMessage.getSoapBody() != null) {
                soapFault = soapMessage.getSoapBody().getFault();
            }
            
            // Throw custom exception carrying the raw SOAP XML
            throw new SunatSoapFaultException(rawFaultXml, soapFault);
        } else {
            throw new IOException("Received non-SOAP message fault: " + message);
        }
    }
}
