
package modelo;

public abstract class PadreElec {
    
    protected String nombre, marca;
    protected int precio, serial;

    public PadreElec(String nombre, String marca, int precio, int serial) {
        this.nombre = nombre;
        this.marca = marca;
        this.precio = precio;
        this.serial = serial;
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
    public int getPrecio() {
        return precio;
    }
    public void setPrecio(int precio) {
        this.precio = precio;
    }
    public int getSerial() {
        return serial;
    }
    public void setSerial(int serial) {
        this.serial = serial;
    }
    @Override
    public String toString() {
        return "padreElec [nombre=" + nombre + ", marca=" + marca + ", precio=" + precio + ", serial=" + serial + "]";
    }
    
    
    
    
}
//modelo=clases , controlador=menus o usos, vista 