package PruebasPOOAnimal;

public abstract class Animal{
    String nombrePilaClaseMadre;
    String nombreDuenoClaseMadre;

    public Animal(){}

    public Animal(String nombrePila, String nombreDueno){
        this.nombrePilaClaseMadre = nombrePila;
        this.nombreDuenoClaseMadre = nombreDueno;
    }

    public void setNombreDuenoClaseMadre(String nombreDueno) {
        this.nombreDuenoClaseMadre = nombreDueno;
    }

    public String getNombreDuenoClaseMadre() {
        return nombreDuenoClaseMadre;
    }

    public void setNombrePilaClaseMadre(String nombrePila){
        this.nombrePilaClaseMadre = nombrePila;
    }

    public String getNombrePilaClaseMadre(){
        return nombrePilaClaseMadre;
    }

    public abstract void hablar();
}

