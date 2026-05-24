package com.example.sunat.controller;

import com.example.sunat.dto.SunatConsultRequest;
import com.example.sunat.dto.SunatRequest;
import com.example.sunat.dto.SunatResponse;
import com.example.sunat.service.SunatSoapClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.gob.sunat.service.GetStatusResponse;
import pe.gob.sunat.service.GetStatusCdrResponse;
import pe.gob.sunat.service.SendBillResponse;
import pe.gob.sunat.service.SendPackResponse;
import pe.gob.sunat.service.SendSummaryResponse;

import com.example.sunat.util.CdrParser;
import java.util.Base64;

@RestController
@RequestMapping("/api/sunat")
public class SunatRestController {

    private final SunatSoapClient sunatSoapClient;

    @Autowired
    public SunatRestController(SunatSoapClient sunatSoapClient) {
        this.sunatSoapClient = sunatSoapClient;
    }

    @PostMapping("/send-bill")
    public ResponseEntity<SunatResponse> sendBill(@RequestBody SunatRequest request) {
        if (request.getFileName() == null || request.getFileName().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new SunatResponse(false, "El nombre del archivo (fileName) es requerido"));
        }
        if (request.getContentFileB64() == null || request.getContentFileB64().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new SunatResponse(false, "El contenido del archivo en base64 (contentFileB64) es requerido"));
        }

        byte[] contentFile = Base64.getDecoder().decode(request.getContentFileB64().trim());
        SendBillResponse clientResponse = sunatSoapClient.sendBill(
                request.getFileName(),
                contentFile,
                request.getUsername(),
                request.getPassword()
        );

        SunatResponse response = new SunatResponse(true, "Comprobante enviado y aceptado con éxito");
        if (clientResponse.getApplicationResponse() != null) {
            byte[] cdrBytes = clientResponse.getApplicationResponse();
            response.setCdrFileB64(Base64.getEncoder().encodeToString(cdrBytes));
            CdrParser.CdrInfo cdrInfo = CdrParser.parseCdr(cdrBytes);
            if (cdrInfo != null) {
                response.setCdrCode(cdrInfo.getCode());
                response.setCdrMessage(cdrInfo.getDescription());
                if (cdrInfo.getNotes() != null && !cdrInfo.getNotes().isEmpty()) {
                    response.setCdrNotes(cdrInfo.getNotes());
                }
                response.setMessage("Comprobante aceptado - Código: " + cdrInfo.getCode() + " - " + cdrInfo.getDescription());
            }
        }
        return ResponseEntity.ok(response);
    }

    @PostMapping("/send-summary")
    public ResponseEntity<SunatResponse> sendSummary(@RequestBody SunatRequest request) {
        if (request.getFileName() == null || request.getFileName().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new SunatResponse(false, "El nombre del archivo (fileName) es requerido"));
        }
        if (request.getContentFileB64() == null || request.getContentFileB64().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new SunatResponse(false, "El contenido del archivo en base64 (contentFileB64) es requerido"));
        }

        byte[] contentFile = Base64.getDecoder().decode(request.getContentFileB64().trim());
        SendSummaryResponse clientResponse = sunatSoapClient.sendSummary(
                request.getFileName(),
                contentFile,
                request.getUsername(),
                request.getPassword()
        );

        SunatResponse response = new SunatResponse(true, "Resumen diario enviado con éxito");
        response.setTicket(clientResponse.getTicket());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/send-pack")
    public ResponseEntity<SunatResponse> sendPack(@RequestBody SunatRequest request) {
        if (request.getFileName() == null || request.getFileName().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new SunatResponse(false, "El nombre del archivo (fileName) es requerido"));
        }
        if (request.getContentFileB64() == null || request.getContentFileB64().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new SunatResponse(false, "El contenido del archivo en base64 (contentFileB64) es requerido"));
        }

        byte[] contentFile = Base64.getDecoder().decode(request.getContentFileB64().trim());
        SendPackResponse clientResponse = sunatSoapClient.sendPack(
                request.getFileName(),
                contentFile,
                request.getUsername(),
                request.getPassword()
        );

        SunatResponse response = new SunatResponse(true, "Paquete de comprobantes enviado con éxito");
        response.setTicket(clientResponse.getTicket());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/get-status")
    public ResponseEntity<SunatResponse> getStatus(
            @RequestParam String ticket,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String password) {
        
        if (ticket == null || ticket.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new SunatResponse(false, "El número de ticket es requerido"));
        }

        GetStatusResponse clientResponse = sunatSoapClient.getStatus(ticket.trim(), username, password);
        
        SunatResponse response = new SunatResponse(true, "Consulta de ticket realizada con éxito");
        if (clientResponse.getStatus() != null) {
            response.setMessage("Estado del ticket: " + clientResponse.getStatus().getStatusCode());
            if (clientResponse.getStatus().getContent() != null) {
                byte[] cdrBytes = clientResponse.getStatus().getContent();
                response.setCdrFileB64(Base64.getEncoder().encodeToString(cdrBytes));
                CdrParser.CdrInfo cdrInfo = CdrParser.parseCdr(cdrBytes);
                if (cdrInfo != null) {
                    response.setCdrCode(cdrInfo.getCode());
                    response.setCdrMessage(cdrInfo.getDescription());
                    if (cdrInfo.getNotes() != null && !cdrInfo.getNotes().isEmpty()) {
                        response.setCdrNotes(cdrInfo.getNotes());
                    }
                    response.setMessage("Ticket procesado - Estado: " + clientResponse.getStatus().getStatusCode() + 
                            " - CDR Código: " + cdrInfo.getCode() + " - " + cdrInfo.getDescription());
                }
            }
        }
        return ResponseEntity.ok(response);
    }

    @PostMapping("/get-status-cdr")
    public ResponseEntity<SunatResponse> getStatusCdr(@RequestBody SunatConsultRequest request) {
        if (request.getRucComprobante() == null || request.getRucComprobante().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new SunatResponse(false, "El RUC del comprobante (rucComprobante) es requerido"));
        }
        if (request.getTipoComprobante() == null || request.getTipoComprobante().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new SunatResponse(false, "El tipo de comprobante (tipoComprobante) es requerido"));
        }
        if (request.getSerieComprobante() == null || request.getSerieComprobante().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new SunatResponse(false, "La serie del comprobante (serieComprobante) es requerido"));
        }
        if (request.getNumeroComprobante() == null || request.getNumeroComprobante().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new SunatResponse(false, "El número del comprobante (numeroComprobante) es requerido"));
        }

        GetStatusCdrResponse clientResponse = sunatSoapClient.getStatusCdr(
                request.getRucComprobante().trim(),
                request.getTipoComprobante().trim(),
                request.getSerieComprobante().trim(),
                request.getNumeroComprobante().trim(),
                request.getUsername(),
                request.getPassword()
        );

        SunatResponse response = new SunatResponse(true, "Consulta de CDR realizada con éxito");
        if (clientResponse.getStatusCdr() != null) {
            response.setMessage("Estado: " + clientResponse.getStatusCdr().getStatusCode() + " - " + clientResponse.getStatusCdr().getStatusMessage());
            if (clientResponse.getStatusCdr().getContent() != null) {
                byte[] cdrBytes = clientResponse.getStatusCdr().getContent();
                response.setCdrFileB64(Base64.getEncoder().encodeToString(cdrBytes));
                 CdrParser.CdrInfo cdrInfo = CdrParser.parseCdr(cdrBytes);
                 if (cdrInfo != null) {
                     response.setCdrCode(cdrInfo.getCode());
                     response.setCdrMessage(cdrInfo.getDescription());
                     if (cdrInfo.getNotes() != null && !cdrInfo.getNotes().isEmpty()) {
                         response.setCdrNotes(cdrInfo.getNotes());
                     }
                     response.setMessage("Consulta CDR exitosa - Estado: " + clientResponse.getStatusCdr().getStatusCode() + 
                             " - " + clientResponse.getStatusCdr().getStatusMessage() + 
                             " - CDR Código: " + cdrInfo.getCode() + " - " + cdrInfo.getDescription());
                 }
            }
        }
        return ResponseEntity.ok(response);
    }
}
