import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        ////////////////////////////////////// PUNTO B
        String patente1 = "ABC 123";
        String descripcion1 = "Volvo grande";
        String[] conductores1 = {"Carlos","Jose", "Mario"};

        String tipoCarga1 = "Cemento";
        String tipoCarga2 = "Piedra";
        String tipoCarga3 = "Madera";

        // Al instanciar el objeto camion, se crea  el arrayList
        Vehiculo camion1 = new Vehiculo(); // Creo el objeto Vehiculo

        //Instancio un objeto Destino y luego lo relleno
        Destino destinos1 = new Destino(); //Creo el objeto destinos
        destinos1.rellenarDestino("Santa Fe",tipoCarga1, 150 ); //Relleno dos lados del destino

        // Relleno el objeto camion y la lista aun no
        camion1.rellenarVehiculo(patente1, descripcion1, conductores1); //Le paso los atributos a camion1

        // Ahora si agrego un elemento a la lista
        camion1.registrarDestino(destinos1);


        camion1.imprimirAtributos();

    }
}