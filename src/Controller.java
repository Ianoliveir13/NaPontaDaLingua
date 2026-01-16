import Models.Jogo;
import Models.Pergunta;
import java.util.Collections;
import java.util.List;
import javax.swing.JOptionPane;

public class Controller {
    private final View view;
    private final Repository repo;
    private Jogo jogo;

    public Controller(View view, Repository repo) {
        this.view = view;
        this.repo = repo;
    }

    public void start() {
        // Configura botões do Menu e Jogo
        this.view.setJogarListener(e -> iniciarNovoJogo());
        this.view.setRespostaListener(e -> processarResposta(e.getActionCommand()));

        // Botão de reiniciar
        this.view.setFimDeJogoListeners(
                e -> iniciarNovoJogo(), // Botão Tente Novamente
                e -> System.exit(0)     // Botão fecha o programa
        );

        this.view.mostrarMenu();
    }

    private void iniciarNovoJogo() {
        try {
            List<Pergunta> listaPerguntas = repo.buscarPerguntass();
            Collections.shuffle(listaPerguntas);

            if (listaPerguntas.isEmpty()) return;

            Pergunta[] arrayPerguntas = listaPerguntas.toArray(new Pergunta[0]);
            this.jogo = new Jogo(1, arrayPerguntas);

            view.atualizarPontuacao();
            view.mostrarJogo();
            atualizarView(); // Mostra a primeira pergunta
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void processarResposta(String comando) {
        if (jogo == null || jogo.acabou()) return;

        try {
            int indiceEscolhido = Integer.parseInt(comando);
            jogo.responder(indiceEscolhido);
            view.atualizarPontuacao(jogo.getPontuacao());

            // Ver se o jogo acabou
            if (jogo.acabou()) {
                boolean venceu = jogo.venceu();
                // Chama a nova tela de fim em vez do JOptionPane
                view.mostrarFim(venceu, jogo.getPontuacao());
            } else {
                atualizarView();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void atualizarView() {
        if (!jogo.acabou()) {
            view.atualizarPergunta(jogo.getPerguntaAtual());
        }
    }
}