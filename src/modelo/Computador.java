
package modelo;

public class Computador extends PadreElec{
    
    protected String cablePoder, provedor;

    public Computador(String nombre, String marca, int serial, int id, float precio, String cablePoder,
            String provedor) {
        super(nombre, marca, serial, id, precio);
        this.cablePoder = cablePoder;
        this.provedor = provedor;
    }

    public String getCablePoder() {
        return cablePoder;
    }

    public void setCablePoder(String cablePoder) {
        this.cablePoder = cablePoder;
    }

    public String getProvedor() {
        return provedor;
    }

    public void setProvedor(String provedor) {
        this.provedor = provedor;
    }

    @Override
    public String toString() {
        return "Computador [nombre=" + nombre + ", marca=" + marca + ", cablePoder=" + cablePoder + ", provedor="
                + provedor + ", serial=" + serial + ", id=" + id + ", precio=" + precio + "]";
    }


}
