package PruebasPOOAnimal;

public class Primate extends Animal{
    String region;

    public Primate(){}
    public Primate(String region){
        this.region = region;
    }

    @Override

    public void hablar(){
        System.out.println("Hola, soy un primate");
    }


}