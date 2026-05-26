package Flyweight;

import java.util.ArrayList;
import java.util.List;

public class Mapa {

    private List<Inimigo> inimigos = new ArrayList<>();

    public void adicionarInimigo(String nome, int posicaoX, int posicaoY, String especie, String elemento) {
        TipoInimigo tipoInimigo = TipoInimigoFactory.getTipoInimigo(especie, elemento);
        Inimigo inimigo = new Inimigo(nome, posicaoX, posicaoY, tipoInimigo);
        inimigos.add(inimigo);
    }

    public List<String> obterInimigos() {
        List<String> saida = new ArrayList<String>();

        for (Inimigo inimigo : this.inimigos) {
            saida.add(inimigo.obterInimigo());
        }

        return saida;
    }
}