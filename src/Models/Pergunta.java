package Models;

import java.util.UUID;

public class Pergunta {
    private final int id;
    private final String pergunta;
    private final String[] respostas;
    private final int indice_certo;
    private final Dificuldade dificuldade;

    public Pergunta(int id, String pergunta, String[] respostas, int indice_certo, Dificuldade dificuldade) {
        this.id = id;
        this.pergunta = pergunta;
        this.respostas = respostas;
        this.indice_certo = indice_certo;
        this.dificuldade = dificuldade;
    }

    public int getId() {
        return id;
    }

    public String getPergunta() {
        return pergunta;
    }

    public String[] getRespostas() {
        return respostas;
    }

    public int getIndice_certo() {
        return indice_certo;
    }

    public Dificuldade getDificuldade() {
        return dificuldade;
    }
}
