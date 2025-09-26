import controller.ComputadorController;

public class App {
    public static void main(String[] args) throws Exception {
       
        ComputadorController computadorController = new ComputadorController();

        Boolean c1 = computadorController.agregarComputador("hp", "hp", 1, 300.000f, "si", "si");

        System.out.println(c1);

        computadorController.mostrarComputador();

 
    }
}
