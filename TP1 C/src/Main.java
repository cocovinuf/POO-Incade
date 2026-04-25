import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ////////////////////////////////////// PUNTO C
        String[] conductores1 = {"Carlos","Jose", "Mario"};
        String[] conductores2 = {"Martin", "Ignacio", "Juan"};
        String[] conductores3 = {"Andres", "Matias", "Santiago"};

        String tipoCarga1 = "Cemento";
        String tipoCarga2 = "Piedra";
        String tipoCarga3 = "Madera";

        // Al instanciar el objeto camion, se crea  el arrayList
        Vehiculo camion1 = new Vehiculo(); // Creo el objeto Vehiculo
        Vehiculo camion2 = new Vehiculo();
        Vehiculo camion3 = new Vehiculo();


        //Relleno primero los datos hardcodeados
        camion1.setConductores(conductores1);
        camion2.setConductores(conductores2);
        camion3.setConductores(conductores3);

        // Creo una lista de vehiculos y destinos que despues pueda recorrer con el for
        List<Vehiculo> listaVehiculos = new ArrayList<>();
        List<Destino> listaDestinos = new ArrayList<>();

        //Relleno la lista con los vehiculos que ya tengo
        listaVehiculos.add(camion1);
        listaVehiculos.add(camion2);
        listaVehiculos.add(camion3);


        //Genero el lector para datos
        Scanner lector = new Scanner(System.in);

        //Solicito por consola los datos y los cargo en el vehiculo correspondiente a la vuelta
        for (int i = 1; i < 4; i++) {

            Vehiculo v = listaVehiculos.get(i-1);


            System.out.println("Ingrese la patente del vehiculo " + i);
            String patente = lector.nextLine();
            v.setPatente(patente);

            System.out.println("Ingrese la descripcion del vehiculo " + i);
            String descripcion = lector.nextLine();
            v.setDescripcion(descripcion);

            System.out.println("Ingrese un destino para el vehiculo " + i);
            Destino d1 = new Destino();
            String destino1 = lector.nextLine();
            d1.setLugar(destino1);
            v.registrarDestino(d1);

            System.out.println("Ingrese otro destino para el vehiculo " + i);
            Destino d2 = new Destino();
            String destino2= lector.nextLine();
            d2.setLugar(destino2);
            v.registrarDestino(d2);

            System.out.println("Indique el valor de la carga 1: ");
            Double valorCarga = lector.nextDouble();
            lector.nextLine();
            d1.setValorCarga(valorCarga);

            System.out.println("Indique el valor de la carga 2: ");
            Double valorCarga2 = lector.nextDouble();
            lector.nextLine();
            d2.setValorCarga(valorCarga2);

        }

        for (int i = 0; i < 3; i++) {
            Vehiculo camion = listaVehiculos.get(i);
            camion.generarReporte();

        }


    }
}