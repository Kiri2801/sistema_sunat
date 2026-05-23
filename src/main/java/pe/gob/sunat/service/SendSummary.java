package pe.gob.sunat.service;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "sendSummary", propOrder = {
    "fileName",
    "contentFile",
    "partyType"
})
@XmlRootElement(name = "sendSummary")
public class SendSummary {

    protected String fileName;
    protected byte[] contentFile;
    protected String partyType;

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String value) {
        this.fileName = value;
    }

    public byte[] getContentFile() {
        return contentFile;
    }

    public void setContentFile(byte[] value) {
        this.contentFile = value;
    }

    public String getPartyType() {
        return partyType;
    }

    public void setPartyType(String value) {
        this.partyType = value;
    }
}
