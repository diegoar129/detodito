
package modelo;

public class Periferico extends PadreElec{
    
    protected String subCategorias;

    public Periferico(String nombre, String marca, int precio, int serial, String subCategorias) {
        super(nombre, marca, precio, serial);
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
        return "periferico{" + "subCategorias=" + subCategorias + '}';
    }
    
    
}
