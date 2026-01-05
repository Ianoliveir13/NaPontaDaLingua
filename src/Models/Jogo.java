package Models;

import java.util.UUID;

public class Jogo {
    private int id;
    private Pergunta[] perguntas;
    private int perguntaAtual;
    private int pontuacao;

    public Jogo(int id, Pergunta[] perguntas) {
        this.id = id;
        this.perguntas = perguntas;
        this.perguntaAtual = 0;
        this.pontuacao = 0;
    }

    public Pergunta getPerguntaAtual() {
        return this.perguntas[this.perguntaAtual];
    }

    public boolean acabou() {
        return this.perguntaAtual >= perguntas.length;
    }

    public void responder(int indiceResposta) {
        Pergunta perguntaAtual = getPerguntaAtual();

        if (perguntaAtual.getIndice_certo() == indiceResposta) {
            switch (perguntaAtual.getDificuldade()) {
                case FACIL -> this.pontuacao += 1;
                case MEDIA -> this.pontuacao += 3;
                case DIFICIL -> this.pontuacao += 5;
            }
        }
        this.perguntaAtual++;
    }
}
