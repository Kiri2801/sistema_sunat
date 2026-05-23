package pe.gob.sunat.service;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "statusCdrResponse", propOrder = {
    "content",
    "statusCode",
    "statusMessage"
})
public class StatusCdrResponse {

    protected byte[] content;
    protected String statusCode;
    protected String statusMessage;

    public byte[] getContent() {
        return content;
    }

    public void setContent(byte[] value) {
        this.content = value;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String value) {
        this.statusCode = value;
    }

    public String getStatusMessage() {
        return statusMessage;
    }

    public void setStatusMessage(String value) {
        this.statusMessage = value;
    }
}
