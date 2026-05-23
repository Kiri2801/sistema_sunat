package com.example.sunat;

import com.example.sunat.service.SunatSoapClient;
import com.example.sunat.exception.SunatSoapFaultException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Base64;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class SunatClientTest {

    @Autowired
    private SunatSoapClient sunatSoapClient;

    @Test
    public void testSendBillShouldTriggerSoapFault() {
        System.out.println("=== INICIANDO PRUEBA DE CLIENTE SOAP SUNAT ===");
        
        // Dummy 1-byte zip content
        byte[] dummyZip = Base64.getDecoder().decode("UEsFBgAAAAAAAAAAAAAAAAAAAAAAAA==");
        
        // We expect a SOAP Fault exception to be thrown because we are sending a dummy zip to the endpoint
        SunatSoapFaultException exception = assertThrows(SunatSoapFaultException.class, () -> {
            sunatSoapClient.sendBill("20123456789-20-R001-1.zip", dummyZip, "20123456789MODDATOS", "MODDATOS");
        });
        
        System.out.println("Excepción capturada con éxito!");
        System.out.println("Mensaje de error: " + exception.getMessage());
        System.out.println("Código de error SOAP: " + exception.getFaultCode());
        System.out.println("XML de Error SOAP Completo:");
        System.out.println(exception.getRawXml());
        
        assertNotNull(exception.getRawXml());
        assertTrue(exception.getRawXml().contains("Envelope"));
        assertTrue(exception.getRawXml().contains("Fault"));
        
        System.out.println("=== PRUEBA DE CLIENTE SOAP SUNAT FINALIZADA ===");
    }

    @Test
    public void testGetStatusCdrShouldTriggerSoapFault() {
        System.out.println("=== INICIANDO PRUEBA DE CONSULTA CDR SOAP SUNAT ===");
        
        // We expect a SOAP Fault exception to be thrown because we are querying a non-existent document
        SunatSoapFaultException exception = assertThrows(SunatSoapFaultException.class, () -> {
            sunatSoapClient.getStatusCdr(
                "20123456789", 
                "20", 
                "R001", 
                "99999", 
                "20123456789MODDATOS", 
                "MODDATOS"
            );
        });
        
        System.out.println("Excepción capturada con éxito en Consulta CDR!");
        System.out.println("Mensaje de error: " + exception.getMessage());
        System.out.println("XML de Error SOAP Completo:");
        System.out.println(exception.getRawXml());
        
        assertNotNull(exception.getRawXml());
        assertTrue(exception.getRawXml().contains("Envelope"));
        assertTrue(exception.getRawXml().contains("Fault"));
        
        System.out.println("=== PRUEBA DE CONSULTA CDR SOAP SUNAT FINALIZADA ===");
    }
}
