package Flyweight;

public class Inimigo {

    private String nome;
    private int posicaoX;
    private int posicaoY;
    private TipoInimigo tipoInimigo;

    public Inimigo(String nome, int posicaoX, int posicaoY, TipoInimigo tipoInimigo) {
        this.nome = nome;
        this.posicaoX = posicaoX;
        this.posicaoY = posicaoY;
        this.tipoInimigo = tipoInimigo;
    }

    public String obterInimigo() {
        return "Inimigo{" +
                "nome='" + this.nome + '\'' +
                ", posicaoX=" + this.posicaoX +
                ", posicaoY=" + this.posicaoY +
                ", especie='" + tipoInimigo.getEspecie() + '\'' +
                ", elemento='" + tipoInimigo.getElemento() + '\'' +
                '}';
    }
}