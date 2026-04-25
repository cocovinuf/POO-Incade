package PruebasPOOAnimal;

public class Pez extends Animal{
    String agua;

    public Pez(){}
    public Pez(String agua){
        this.agua = agua;
    }

    @Override
    public void hablar(){
        System.out.println("Hola, soy un pez");
    }
}