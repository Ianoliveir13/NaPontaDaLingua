import Models.Jogo;
import Models.Pergunta;
import java.util.Collections;
import java.util.List;
import javax.swing.JOptionPane;

public class Controller {
    private View view;
    private Repository repo;
    private Jogo jogo;

    public Controller(View view, Repository repo) {
        this.view = view;
        this.repo = repo;
    }

    public void start() {
        // Configura botões do Menu e Jogo
        this.view.setJogarListener(e -> iniciarNovoJogo());
        this.view.setRespostaListener(e -> processarResposta(e.getActionCommand()));

        // --- CONFIGURA OS NOVOS BOTÕES DE FIM DE JOGO ---
        this.view.setFimDeJogoListeners(
                e -> iniciarNovoJogo(), // Botão Tente Novamente: reinicia o jogo
                e -> System.exit(0)     // Botão Sair: fecha o programa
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

            view.atualizarPontuacao(0);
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

            // Verifica se o jogo acabou com as novas regras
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