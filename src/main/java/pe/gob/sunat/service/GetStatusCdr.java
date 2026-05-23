package pe.gob.sunat.service;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getStatusCdr", propOrder = {
    "rucComprobante",
    "tipoComprobante",
    "serieComprobante",
    "numeroComprobante"
})
@XmlRootElement(name = "getStatusCdr")
public class GetStatusCdr {

    protected String rucComprobante;
    protected String tipoComprobante;
    protected String serieComprobante;
    protected String numeroComprobante;

    public String getRucComprobante() {
        return rucComprobante;
    }

    public void setRucComprobante(String value) {
        this.rucComprobante = value;
    }

    public String getTipoComprobante() {
        return tipoComprobante;
    }

    public void setTipoComprobante(String value) {
        this.tipoComprobante = value;
    }

    public String getSerieComprobante() {
        return serieComprobante;
    }

    public void setSerieComprobante(String value) {
        this.serieComprobante = value;
    }

    public String getNumeroComprobante() {
        return numeroComprobante;
    }

    public void setNumeroComprobante(String value) {
        this.numeroComprobante = value;
    }
}
