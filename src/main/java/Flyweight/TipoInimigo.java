package Flyweight;

public class TipoInimigo {

    private String especie;
    private String elemento;

    public TipoInimigo(String especie, String elemento) {
        this.especie = especie;
        this.elemento = elemento;
    }

    public String getEspecie() {
        return especie;
    }

    public String getElemento() {
        return elemento;
    }
}