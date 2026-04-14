package service;

import model.Partida;

public class PartidaService {

    public String definirResultado(Partida partida) {

        // -------------------------
        // 1. REGRA PRINCIPAL: GOLS
        // -------------------------

        // Se Time A fez mais gols → vence
        if (partida.getGolsTimeA() > partida.getGolsTimeB()) {
            return partida.getTimeA().getNome();
        }

        // Se Time B fez mais gols → vence
        else if (partida.getGolsTimeB() > partida.getGolsTimeA()) {
            return partida.getTimeB().getNome();
        }

        // -------------------------
        // 2. DESEMPATE: VERMELHOS
        // -------------------------

        // Menos cartões vermelhos vence
        if (partida.getVermelhosTimeA() < partida.getVermelhosTimeB()) {
            return partida.getTimeA().getNome();
        }

        else if (partida.getVermelhosTimeB() < partida.getVermelhosTimeA()) {
            return partida.getTimeB().getNome();
        }

        // -------------------------
        // 3. DESEMPATE: AMARELOS
        // -------------------------

        // Menos cartões amarelos vence
        if (partida.getAmarelosTimeA() < partida.getAmarelosTimeB()) {
            return partida.getTimeA().getNome();
        }

        else if (partida.getAmarelosTimeB() < partida.getAmarelosTimeA()) {
            return partida.getTimeB().getNome();
        }

        // -------------------------
        // 4. EMPATE TOTAL
        // -------------------------

        // Se tudo for igual
        return "EMPATE";
    }
}