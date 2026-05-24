package com.example.sunat.exception;

import com.example.sunat.dto.SunatResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.ws.client.WebServiceIOException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(SunatSoapFaultException.class)
    public ResponseEntity<SunatResponse> handleSunatSoapFault(SunatSoapFaultException ex) {
        SunatResponse response = new SunatResponse();
        response.setSuccess(false);
        
        String code = ex.getCode();
        String string = ex.getFaultString();
        String detail = ex.getDetailMessage();
        String message = (detail != null && !detail.isEmpty()) ? detail : string;
        
        response.setCode(code);
        response.setString(string);
        response.setDetail(detail);
        response.setXml(ex.getRawXml());
        response.setErrorXml(ex.getRawXml());
        response.setMessage("Error devuelto por SUNAT (SOAP Fault): " + message);
        
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(WebServiceIOException.class)
    public ResponseEntity<SunatResponse> handleWebServiceIOException(WebServiceIOException ex) {
        SunatResponse response = new SunatResponse();
        response.setSuccess(false);
        response.setMessage("Error de comunicación con SUNAT: El servidor de SUNAT no se encuentra disponible, " +
                "está fuera de línea o la petición tardó demasiado en responder (Timeout). Detalle: " + ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.GATEWAY_TIMEOUT); // 504 Gateway Timeout
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<SunatResponse> handleIllegalArgument(IllegalArgumentException ex) {
        SunatResponse response = new SunatResponse(false, "Parámetro inválido: " + ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<SunatResponse> handleGenericException(Exception ex) {
        SunatResponse response = new SunatResponse(false, "Error inesperado en la integración: " + ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
