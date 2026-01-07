package Models;

public class Jogo {
    private int id;
    private Pergunta[] perguntas;
    private int perguntaAtual;
    private int pontuacao;
    private int erros;

    public Jogo(int id, Pergunta[] perguntas) {
        this.id = id;
        this.perguntas = perguntas;
        this.perguntaAtual = 0;
        this.pontuacao = 0;
        this.erros = 0; // Começa com zero erros
    }

    public Pergunta getPerguntaAtual() {
        return this.perguntas[this.perguntaAtual];
    }

    // Lógica atualizada para definir se o jogo acabou
    public boolean acabou() {
        // Acaba se: Acabaram as perguntas OU pontuação >= 200 OU erros > 5
        return this.perguntaAtual >= perguntas.length || this.pontuacao >= 200 || this.erros > 5;
    }

    // Verificadores para saber se ganhou ou perdeu
    public boolean venceu() {
        return this.pontuacao >= 200;
    }

    public int getPontuacao() {
        return this.pontuacao;
    }

    public void responder(int indiceResposta) {
        Pergunta perguntaAtual = getPerguntaAtual();

        if (perguntaAtual.getIndice_certo() == indiceResposta) {
            switch (perguntaAtual.getDificuldade()) {
                case FACIL -> this.pontuacao += 10; // Aumentei os pontos para ser possível chegar a 200
                case MEDIA -> this.pontuacao += 20;
                case DIFICIL -> this.pontuacao += 30;
            }
        } else {
            // Se errou, aumenta o contador
            this.erros++;
        }
        this.perguntaAtual++;
    }
}