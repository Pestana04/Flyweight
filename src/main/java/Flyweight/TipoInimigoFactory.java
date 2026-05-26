package Flyweight;

import java.util.HashMap;
import java.util.Map;

public class TipoInimigoFactory {

    private static Map<String, TipoInimigo> tipos = new HashMap<>();

    public static TipoInimigo getTipoInimigo(String especie, String elemento) {
        String chave = especie + "-" + elemento;

        TipoInimigo tipoInimigo = tipos.get(chave);

        if (tipoInimigo == null) {
            tipoInimigo = new TipoInimigo(especie, elemento);
            tipos.put(chave, tipoInimigo);
        }

        return tipoInimigo;
    }

    public static int getTotalTipos() {
        return tipos.size();
    }
}