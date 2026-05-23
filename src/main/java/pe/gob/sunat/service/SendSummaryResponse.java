package pe.gob.sunat.service;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "sendSummaryResponse", propOrder = {
    "ticket"
})
@XmlRootElement(name = "sendSummaryResponse")
public class SendSummaryResponse {

    protected String ticket;

    public String getTicket() {
        return ticket;
    }

    public void setTicket(String value) {
        this.ticket = value;
    }
}
