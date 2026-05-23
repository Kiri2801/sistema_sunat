package com.example.sunat.service;

import com.example.sunat.soap.interceptor.SunatSecurityContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;
import org.springframework.ws.soap.client.core.SoapActionCallback;
import pe.gob.sunat.service.*;

@Service
public class SunatSoapClient {

    private final WebServiceTemplate webServiceTemplate;

    @Value("${sunat.consult.endpoint.url}")
    private String consultEndpointUrl;

    @Autowired
    public SunatSoapClient(WebServiceTemplate webServiceTemplate) {
        this.webServiceTemplate = webServiceTemplate;
    }

    /**
     * Sends an electronic document (zipped XML) to SUNAT.
     * 
     * @param fileName Name of the ZIP file.
     * @param contentFile Base64-decoded ZIP content bytes.
     * @param username SOL Username (optional, can be null to use default).
     * @param password SOL Password (optional, can be null to use default).
     * @return SendBillResponse containing the CDR (zipped XML response).
     */
    public SendBillResponse sendBill(String fileName, byte[] contentFile, String username, String password) {
        SendBill request = new SendBill();
        request.setFileName(fileName);
        request.setContentFile(contentFile);

        try {
            SunatSecurityContext.setCredentials(username, password);
            Object response = webServiceTemplate.marshalSendAndReceive(
                    request,
                    new SoapActionCallback("urn:sendBill")
            );
            if (response instanceof SendBillResponse) {
                return (SendBillResponse) response;
            } else {
                throw new RuntimeException("Respuesta inesperada de SUNAT (no es del tipo esperado): se recibió un objeto de tipo " + 
                        (response != null ? response.getClass().getName() : "null") + 
                        " en lugar de SendBillResponse.");
            }
        } finally {
            SunatSecurityContext.clear();
        }
    }

    /**
     * Sends a summary or batch communication to SUNAT.
     */
    public SendSummaryResponse sendSummary(String fileName, byte[] contentFile, String username, String password) {
        SendSummary request = new SendSummary();
        request.setFileName(fileName);
        request.setContentFile(contentFile);

        try {
            SunatSecurityContext.setCredentials(username, password);
            Object response = webServiceTemplate.marshalSendAndReceive(
                    request,
                    new SoapActionCallback("urn:sendSummary")
            );
            if (response instanceof SendSummaryResponse) {
                return (SendSummaryResponse) response;
            } else {
                throw new RuntimeException("Respuesta inesperada de SUNAT (no es del tipo esperado): se recibió un objeto de tipo " + 
                        (response != null ? response.getClass().getName() : "null") + 
                        " en lugar de SendSummaryResponse.");
            }
        } finally {
            SunatSecurityContext.clear();
        }
    }

    /**
     * Sends a pack/bundle of documents to SUNAT.
     */
    public SendPackResponse sendPack(String fileName, byte[] contentFile, String username, String password) {
        SendPack request = new SendPack();
        request.setFileName(fileName);
        request.setContentFile(contentFile);

        try {
            SunatSecurityContext.setCredentials(username, password);
            Object response = webServiceTemplate.marshalSendAndReceive(
                    request,
                    new SoapActionCallback("urn:sendPack")
            );
            if (response instanceof SendPackResponse) {
                return (SendPackResponse) response;
            } else {
                throw new RuntimeException("Respuesta inesperada de SUNAT (no es del tipo esperado): se recibió un objeto de tipo " + 
                        (response != null ? response.getClass().getName() : "null") + 
                        " en lugar de SendPackResponse.");
            }
        } finally {
            SunatSecurityContext.clear();
        }
    }

    /**
     * Queries the status of a previously submitted ticket.
     */
    public GetStatusResponse getStatus(String ticket, String username, String password) {
        GetStatus request = new GetStatus();
        request.setTicket(ticket);

        try {
            SunatSecurityContext.setCredentials(username, password);
            Object response = webServiceTemplate.marshalSendAndReceive(
                    request,
                    new SoapActionCallback("urn:getStatus")
            );
            if (response instanceof GetStatusResponse) {
                return (GetStatusResponse) response;
            } else {
                throw new RuntimeException("Respuesta inesperada de SUNAT (no es del tipo esperado): se recibió un objeto de tipo " + 
                        (response != null ? response.getClass().getName() : "null") + 
                        " en lugar de GetStatusResponse.");
            }
        } finally {
            SunatSecurityContext.clear();
        }
    }

    /**
     * Queries the status and retrieves the CDR of an individual document.
     */
    public GetStatusCdrResponse getStatusCdr(String rucComprobante, String tipoComprobante, 
                                             String serieComprobante, String numeroComprobante, 
                                             String username, String password) {
        GetStatusCdr request = new GetStatusCdr();
        request.setRucComprobante(rucComprobante);
        request.setTipoComprobante(tipoComprobante);
        request.setSerieComprobante(serieComprobante);
        request.setNumeroComprobante(numeroComprobante);

        try {
            SunatSecurityContext.setCredentials(username, password);
            Object response = webServiceTemplate.marshalSendAndReceive(
                    consultEndpointUrl,
                    request,
                    new SoapActionCallback("urn:getStatusCdr")
            );
            if (response instanceof GetStatusCdrResponse) {
                return (GetStatusCdrResponse) response;
            } else {
                throw new RuntimeException("Respuesta inesperada de SUNAT (no es del tipo esperado): se recibió un objeto de tipo " + 
                        (response != null ? response.getClass().getName() : "null") + 
                        " en lugar de GetStatusCdrResponse.");
            }
        } finally {
            SunatSecurityContext.clear();
        }
    }
}
