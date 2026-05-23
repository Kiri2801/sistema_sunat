package pe.gob.sunat.service;

import jakarta.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory {

    public ObjectFactory() {
    }

    public SendBill createSendBill() {
        return new SendBill();
    }

    public SendBillResponse createSendBillResponse() {
        return new SendBillResponse();
    }

    public SendSummary createSendSummary() {
        return new SendSummary();
    }

    public SendSummaryResponse createSendSummaryResponse() {
        return new SendSummaryResponse();
    }

    public SendPack createSendPack() {
        return new SendPack();
    }

    public SendPackResponse createSendPackResponse() {
        return new SendPackResponse();
    }

    public GetStatus createGetStatus() {
        return new GetStatus();
    }

    public GetStatusResponse createGetStatusResponse() {
        return new GetStatusResponse();
    }

    public StatusResponse createStatusResponse() {
        return new StatusResponse();
    }

    public GetStatusCdr createGetStatusCdr() {
        return new GetStatusCdr();
    }

    public GetStatusCdrResponse createGetStatusCdrResponse() {
        return new GetStatusCdrResponse();
    }

    public StatusCdrResponse createStatusCdrResponse() {
        return new StatusCdrResponse();
    }
}
