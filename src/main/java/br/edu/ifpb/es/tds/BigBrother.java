package br.edu.ifpb.es.tds;

import java.util.*;

/**
 * Referência: https://github.com/robsonagapito/unit-testing-java/blob/master/src/main/java/BigBrother.java
 */
public class BigBrother {

    private Map<String,Integer> paredao;

    public BigBrother() {
        paredao = new HashMap<>();
    }

    public Map<String,Integer> listaParedao() {
        if (paredao.size() < 2) {
            throw new IllegalStateException("Tem menos de 2 candidatos no paredão, paredão ainda não está pronto!");
        }

        return new HashMap<>(paredao);
    }

    public boolean brotherVotado(String brother) {
        return paredao.containsKey(brother);
    }

    public int tamanhoParedao() {
        return paredao.size();
    }

    public void votarBrother(String brother) {
        if(!paredao.containsKey(brother)){
            paredao.put(brother, 0);
        }

        paredao.put(brother, paredao.get(brother) + 1);
    }

    public String brotherEliminado() {
        if (paredao.isEmpty()) {
            throw new IllegalStateException("Nenhum brother cadastrado");
        }

        Iterator<Map.Entry<String, Integer>> it = paredao.entrySet().iterator();
        String name = "";
        Integer biggestValue = 0;
        boolean unico = true;

        while (it.hasNext()) {
            Map.Entry<String, Integer> brow = it.next();
            if (brow.getValue() > biggestValue) {
                name = brow.getKey();
                biggestValue = brow.getValue();
                unico = true;
            } else if (brow.getValue() == biggestValue) {
                unico = false;
            }
        }

        if (biggestValue == 0) {
            throw new IllegalStateException("Brothers sem votos ainda!");
        }

        if (!unico) {
            throw new IllegalStateException("Brothers empatados, reabra a votação!");
        }

        return name;
    }
}