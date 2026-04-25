package PruebasPOOAnimal;

public class Cuadrupedo extends Animal{
    int peso;

    // Constructor vacio
    public Cuadrupedo(){}

    //Constructor lleno pero solo de la clase hija
    public Cuadrupedo(int peso) {
        this.peso = peso;
    }

    // Constructor completo
    public Cuadrupedo(String nombrePila, String nombreDueno, int peso) {
        super(nombrePila, nombreDueno); //Asignacion por clase heredada
        this.peso = peso; // asignacion propia de la clase con constructor normal
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    @Override
    public void hablar(){
        System.out.println("Hola, soy un cuadrupedo");
    }
}

