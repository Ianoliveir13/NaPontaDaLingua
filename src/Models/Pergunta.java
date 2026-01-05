package Models;

import java.util.UUID;

public class Pergunta {
    private int id;
    private String pergunta;
    private String[] respostas;
    private int indice_certo;
    private Dificuldade dificuldade;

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
