package Flyweight;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MapaTest {

    @Test
    void deveRetornarInimigosDoMapa() {
        Mapa mapa = new Mapa();

        mapa.adicionarInimigo("Goblin 1", 10, 20, "Goblin", "Terra");
        mapa.adicionarInimigo("Goblin 2", 15, 25, "Goblin", "Terra");
        mapa.adicionarInimigo("Slime 1", 30, 40, "Slime", "Água");

        assertEquals(Arrays.asList(
                "Inimigo{nome='Goblin 1', posicaoX=10, posicaoY=20, especie='Goblin', elemento='Terra'}",
                "Inimigo{nome='Goblin 2', posicaoX=15, posicaoY=25, especie='Goblin', elemento='Terra'}",
                "Inimigo{nome='Slime 1', posicaoX=30, posicaoY=40, especie='Slime', elemento='Água'}"
        ), mapa.obterInimigos());
    }

    @Test
    void deveReutilizarTiposIguaisDeInimigos() {
        Mapa mapa = new Mapa();

        mapa.adicionarInimigo("Goblin 1", 10, 20, "Goblin", "Terra");
        mapa.adicionarInimigo("Goblin 2", 15, 25, "Goblin", "Terra");
        mapa.adicionarInimigo("Goblin 3", 20, 30, "Goblin", "Terra");
        mapa.adicionarInimigo("Slime 1", 30, 40, "Slime", "Água");

        assertEquals(2, TipoInimigoFactory.getTotalTipos());
    }
}