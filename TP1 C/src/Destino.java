public class Destino {
    private String lugar;
    private String tipoCarga;
    private Double valorCarga;

    public void rellenarDestino(String lugar, String tipoCarga, double valorCarga){
        this.lugar = lugar;
        this.tipoCarga = tipoCarga;
        this.valorCarga = valorCarga;
    }

    public void setLugar(String lugar){
        this.lugar = lugar;
    }

    public String getLugar(){
        return lugar;
    }

    public void setTipoCarga(String c){
        this.tipoCarga = c;
    }

    public void setValorCarga(Double valorCarga) {
        this.valorCarga = valorCarga;
    }

    public double getValorCarga(){
        return valorCarga;
    }


}

