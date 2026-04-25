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

    public void setPatente(String p){
        this.patente = p;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setConductores(String[] conductores) {
        this.conductores = conductores;
    }

    public void setDestinos(List<Destino> destinos) {
        this.destinos = destinos;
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

public void generarReporte(){
    System.out.println("La patente es: " + this.patente);
        System.out.println("Cantidad de destinos alcanzados: " + this.destinos.size());

        double total = 0;

        for (int i = 0 ; i < this.destinos.size() ; i++){
            total += destinos.get(i).getValorCarga();
        }

    System.out.println("El acumulado de valores de cargas es: " + total);

    System.out.println("La descripcion es: " + this.descripcion);

    for (int i = 0; i < this.destinos.size(); i++) {
        System.out.println("Los destinos son:" + destinos.get(i).getLugar());

    }





}


}
