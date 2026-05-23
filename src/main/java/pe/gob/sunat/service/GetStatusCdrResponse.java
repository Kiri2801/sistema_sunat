package pe.gob.sunat.service;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getStatusCdrResponse", propOrder = {
    "statusCdr"
})
@XmlRootElement(name = "getStatusCdrResponse")
public class GetStatusCdrResponse {

    protected StatusCdrResponse statusCdr;

    public StatusCdrResponse getStatusCdr() {
        return statusCdr;
    }

    public void setStatusCdr(StatusCdrResponse value) {
        this.statusCdr = value;
    }
}
