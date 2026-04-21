import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

public class Vehiculo {
    private String patente;
    private String descripcion;
    private String[] conductores;
    private List<String> destinos;

public void rellenarVehiculo(String patenteA, String descripcion, String[] conductores, List<String> destinos){
    this.patente = patenteA;
    this.descripcion = descripcion;
    this.conductores = conductores;
    this.destinos = destinos;
}

public void imprimirAtributos(){
    System.out.println("La patente es: " + patente);
    System.out.println("La descripcion es: " + descripcion);
    System.out.println("Los conductores son: " + Arrays.toString(conductores));
    System.out.println("Los destinos son: " + destinos);
}



}
