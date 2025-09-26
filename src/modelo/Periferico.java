
package modelo;

public class Periferico extends PadreElec{
    
    protected String subCategorias;
    
    public Periferico(String nombre, String marca, int serial, int id, float precio, String subCategorias) {
        super(nombre, marca, serial, id, precio);
        this.subCategorias = subCategorias;
    }

    public String getSubCategorias() {
        return subCategorias;
    }

    public void setSubCategorias(String subCategorias) {
        this.subCategorias = subCategorias;
    }

    @Override
    public String toString() {
        return "Periferico [nombre=" + nombre + ", marca=" + marca + ", subCategorias=" + subCategorias + ", serial="
                + serial + ", id=" + id + ", precio=" + precio + "]";
    }

    
    
}
