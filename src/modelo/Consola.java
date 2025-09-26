
package modelo;

public class Consola extends PadreElec{
    
    private String cablePoder, cableAux;

    public Consola(String nombre, String marca, int serial, int id, float precio, String cablePoder, String cableAux) {
        super(nombre, marca, serial, id, precio);
        this.cablePoder = cablePoder;
        this.cableAux = cableAux;
    }

    public String getCablePoder() {
        return cablePoder;
    }

    public void setCablePoder(String cablePoder) {
        this.cablePoder = cablePoder;
    }

    public String getCableAux() {
        return cableAux;
    }

    public void setCableAux(String cableAux) {
        this.cableAux = cableAux;
    }

    @Override
    public String toString() {
        return "Consola [nombre=" + nombre + ", cablePoder=" + cablePoder + ", marca=" + marca + ", cableAux="
                + cableAux + ", serial=" + serial + ", id=" + id + ", precio=" + precio + "]";
    }

    
    
    
}
