
package modelo;

public abstract class PadreElec {
    
    protected String nombre, marca;
    protected int serial, id;
    protected float precio;
    public PadreElec(String nombre, String marca, int serial, int id, float precio) {
        this.nombre = nombre;
        this.marca = marca;
        this.serial = serial;
        this.id = id;
        this.precio = precio;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public int getSerial() {
        return serial;
    }
    public void setSerial(int serial) {
        this.serial = serial;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public float getPrecio() {
        return precio;
    }
    public void setPrecio(float precio) {
        this.precio = precio;
    }
    @Override
    public String toString() {
        return "PadreElec [nombre=" + nombre + ", marca=" + marca + ", serial=" + serial + ", id=" + id + ", precio="
                + precio + "]";
    }

    
    
}
//modelo=clases , controlador=menus o usos, vista 