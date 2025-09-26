import controller.ComputadorController;

public class App {
    public static void main(String[] args) throws Exception {
       
        ComputadorController computadorController = new ComputadorController();

        Boolean c1 = computadorController.agregarComputador(null, null, 0, null, null);

        System.out.println(c1);


    }
}
