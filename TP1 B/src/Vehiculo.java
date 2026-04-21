import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

public class Vehiculo {
    private String patente;
    private String descripcion;
    private String[] conductores;
    private List<Destino> destinos;

    public Vehiculo(){
        // Cada vez que instancio un vehiculo se crea un arraylist vacio
        this.destinos = new ArrayList<>(); //
    }

public void rellenarVehiculo(String patente, String descripcion, String[] conductores){
    this.patente = patente;
    this.descripcion = descripcion;
    this.conductores = conductores;
}

public void registrarDestino(Destino d){
    this.destinos.add(d);
}

public void imprimirAtributos(){
    System.out.println("La patente es: " + patente);
    System.out.println("La descripcion es: " + descripcion);
    System.out.println("Los conductores son: " + Arrays.toString(conductores));
    System.out.println("Los destinos son: " + destinos);
}



}
