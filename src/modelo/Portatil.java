
package modelo;

public class Portatil extends Consola{
    
    private String bateria, pantalla;

    public Portatil(String nombre, String marca, int serial, int id, float precio, String cablePoder, String cableAux,
            String bateria, String pantalla) {
        super(nombre, marca, serial, id, precio, cablePoder, cableAux);
        this.bateria = bateria;
        this.pantalla = pantalla;
    }

    public String getBateria() {
        return bateria;
    }

    public void setBateria(String bateria) {
        this.bateria = bateria;
    }

    public String getPantalla() {
        return pantalla;
    }

    public void setPantalla(String pantalla) {
        this.pantalla = pantalla;
    }

    @Override
    public String toString() {
        return "Portatil [nombre=" + nombre + ", bateria=" + bateria + ", marca=" + marca + ", pantalla=" + pantalla
                + ", serial=" + serial + ", id=" + id + ", precio=" + precio + "]";
    }

    
    
}
