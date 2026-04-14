package model;

public class Partida {

    // Times participantes
    private Time timeA;
    private Time timeB;

    // Gols de cada time
    private int golsTimeA;
    private int golsTimeB;

    // Cartões amarelos
    private int amarelosTimeA;
    private int amarelosTimeB;

    // Cartões vermelhos
    private int vermelhosTimeA;
    private int vermelhosTimeB;

    // Construtor com validações
    public Partida(Time timeA, Time timeB, int golsTimeA, int golsTimeB,
                   int amarelosTimeA, int amarelosTimeB,
                   int vermelhosTimeA, int vermelhosTimeB) {

        // Validação de regra de negócio:
        // Nenhum valor pode ser negativo
        if (golsTimeA < 0 || golsTimeB < 0 ||
                amarelosTimeA < 0 || amarelosTimeB < 0 ||
                vermelhosTimeA < 0 || vermelhosTimeB < 0) {

            throw new IllegalArgumentException("Valores não podem ser negativos");
        }

        // Atribuição dos valores
        this.timeA = timeA;
        this.timeB = timeB;
        this.golsTimeA = golsTimeA;
        this.golsTimeB = golsTimeB;
        this.amarelosTimeA = amarelosTimeA;
        this.amarelosTimeB = amarelosTimeB;
        this.vermelhosTimeA = vermelhosTimeA;
        this.vermelhosTimeB = vermelhosTimeB;
    }

    // Getters (acesso aos dados)

    public Time getTimeA() { return timeA; }
    public Time getTimeB() { return timeB; }

    public int getGolsTimeA() { return golsTimeA; }
    public int getGolsTimeB() { return golsTimeB; }

    public int getAmarelosTimeA() { return amarelosTimeA; }
    public int getAmarelosTimeB() { return amarelosTimeB; }

    public int getVermelhosTimeA() { return vermelhosTimeA; }
    public int getVermelhosTimeB() { return vermelhosTimeB; }
}