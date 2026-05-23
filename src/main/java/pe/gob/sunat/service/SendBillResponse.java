package pe.gob.sunat.service;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "sendBillResponse", propOrder = {
    "applicationResponse"
})
@XmlRootElement(name = "sendBillResponse")
public class SendBillResponse {

    protected byte[] applicationResponse;

    public byte[] getApplicationResponse() {
        return applicationResponse;
    }

    public void setApplicationResponse(byte[] value) {
        this.applicationResponse = value;
    }
}
