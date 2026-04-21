import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        ////////////////////////////////////// PUNTO A
        String patente1 = "ABC 123";
        String descripcion1 = "Volvo grande";
        String[] conductores1 = {"Carlos","Jose", "Mario"};
        List<String> destinos1 = new ArrayList<>();

        destinos1.add("Rosario");
        destinos1.add("Ituzaingo");
        destinos1.add("Entre Rios");

        Vehiculo camion1 = new Vehiculo();

        camion1.rellenarVehiculo(patente1, descripcion1, conductores1, destinos1);

        camion1.imprimirAtributos();




    }
}