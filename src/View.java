import Models.Pergunta;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class View extends JFrame {
    private CardLayout cardLayout;
    private JPanel painelPrincipal;

    // --- Configuração das Imagens ---
    private static final String CAMINHO_FUNDO_MENU = "fundo.png";
    private static final String CAMINHO_FUNDO_JOGO = "fundo_jogo.png";
    private static final String CAMINHO_FUNDO_FIM = "fundo_fim.png"; // Usa o mesmo do menu para o final

    // --- Componentes ---
    private JButton btnJogar;
    private JLabel labelPergunta;
    private JButton[] botoesResposta;
    private JLabel labelPontuacao;
    private JLabel labelDificuldade;

    // --- Componentes do Fim de Jogo ---
    private JLabel labelResultadoTitulo;
    private JLabel labelResultadoPontos;
    private JButton btnTentarNovamente;
    private JButton btnSair;

    public View() {
        super("Na Ponta da Língua");
        setSize(1280, 720); // Tamanho da janela aumentado
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        painelPrincipal = new JPanel(cardLayout);

        // Adiciona as telas
        painelPrincipal.add(criarTelaMenu(), "MENU");
        painelPrincipal.add(criarTelaJogo(), "JOGO");
        painelPrincipal.add(criarTelaFim(), "FIM");

        add(painelPrincipal);
    }

    // ==========================================
    // 1. TELA DE MENU
    // ==========================================
    private JPanel criarTelaMenu() {
        // Layout BorderLayout para posicionar o botão no rodapé
        JPanel menu = new PainelComFundo(CAMINHO_FUNDO_MENU, new BorderLayout());

        // Painel para o botão ficar no canto inferior esquerdo
        JPanel painelBotao = new JPanel(new FlowLayout(FlowLayout.LEFT, 50, 50));
        painelBotao.setOpaque(false); // Transparente

        btnJogar = new JButton("JOGAR");
        // Estilização do botão
        btnJogar.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnJogar.setBackground(new Color(46, 204, 113)); // Verde Emerald
        btnJogar.setForeground(Color.WHITE);
        btnJogar.setFocusPainted(false);
        btnJogar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(10, 30, 10, 30)
        ));
        btnJogar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        painelBotao.add(btnJogar);
        menu.add(painelBotao, BorderLayout.SOUTH);

        return menu;
    }

    // ==========================================
    // 2. TELA DO JOGO (QUIZ)
    // ==========================================
    private JPanel criarTelaJogo() {
        JPanel jogo = new PainelComFundo(CAMINHO_FUNDO_JOGO, new BorderLayout(10, 10));

        // --- Topo: Pontuação ---
        JPanel painelInfo = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        painelInfo.setOpaque(false); // Transparente

        labelPontuacao = new JLabel("Pontuação: 0");
        labelDificuldade = new JLabel("Dificuldade: -");

        Font fontInfo = new Font("Arial", Font.BOLD, 25);
        Color corTexto = Color.BLACK; // Texto preto (ajuste para Branco se o fundo for escuro)

        labelPontuacao.setFont(fontInfo);
        labelPontuacao.setForeground(corTexto);
        labelDificuldade.setFont(fontInfo);
        labelDificuldade.setForeground(corTexto);

        painelInfo.add(labelPontuacao);
        painelInfo.add(labelDificuldade);
        jogo.add(painelInfo, BorderLayout.NORTH);

        // --- Centro: Pergunta ---
        labelPergunta = new JLabel("Carregando...", SwingConstants.CENTER);
        labelPergunta.setFont(new Font("Arial", Font.BOLD, 28));
        labelPergunta.setForeground(Color.BLACK);

        // MARGENS: Topo=220, Esq=300, Baixo=150, Dir=300 (Seus ajustes)
        labelPergunta.setBorder(BorderFactory.createEmptyBorder(220, 300, 150, 300));

        // Ajuste dinâmico do tamanho da fonte
        labelPergunta.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                int larguraJanela = labelPergunta.getWidth();
                // Cálculo simples para ajustar fonte baseado na largura
                int novoTamanho = larguraJanela / 35;

                if (novoTamanho < 18) novoTamanho = 18;
                if (novoTamanho > 50) novoTamanho = 50;

                labelPergunta.setFont(new Font("Arial", Font.BOLD, novoTamanho));
            }
        });
        jogo.add(labelPergunta, BorderLayout.CENTER);

        // --- Baixo: Botões de Resposta ---
        JPanel painelBotoes = new JPanel(new GridLayout(2, 2, 15, 15));
        painelBotoes.setOpaque(false);
        painelBotoes.setBorder(BorderFactory.createEmptyBorder(20, 20, 30, 20));

        botoesResposta = new JButton[4];
        for (int i = 0; i < 4; i++) {
            botoesResposta[i] = new JButton();
            botoesResposta[i].setFont(new Font("Arial", Font.BOLD, 22));
            botoesResposta[i].setPreferredSize(new Dimension(0, 80));
            botoesResposta[i].setActionCommand(String.valueOf(i));
            botoesResposta[i].setFocusPainted(false);
            painelBotoes.add(botoesResposta[i]);
        }
        jogo.add(painelBotoes, BorderLayout.SOUTH);

        return jogo;
    }

    // ==========================================
    // 3. TELA DE FIM DE JOGO
    // ==========================================
    private JPanel criarTelaFim() {
        JPanel fim = new PainelComFundo(CAMINHO_FUNDO_FIM, new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;

        // Título
        labelResultadoTitulo = new JLabel("FIM DE JOGO");
        labelResultadoTitulo.setFont(new Font("Arial", Font.BOLD, 40));
        labelResultadoTitulo.setForeground(Color.WHITE);
        gbc.gridy = 0;
        fim.add(labelResultadoTitulo, gbc);

        // Pontuação
        labelResultadoPontos = new JLabel("Sua pontuação: 0");
        labelResultadoPontos.setFont(new Font("Arial", Font.BOLD, 24));
        labelResultadoPontos.setForeground(Color.WHITE);
        gbc.gridy = 1;
        fim.add(labelResultadoPontos, gbc);

        // Botões
        JPanel painelBotoesFim = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        painelBotoesFim.setOpaque(false);

        btnTentarNovamente = new JButton("Tente Novamente");
        estilizarBotao(btnTentarNovamente, new Color(46, 204, 113)); // Verde

        btnSair = new JButton("Sair do Jogo");
        estilizarBotao(btnSair, new Color(231, 76, 60)); // Vermelho

        painelBotoesFim.add(btnTentarNovamente);
        painelBotoesFim.add(btnSair);

        gbc.gridy = 2;
        gbc.insets = new Insets(40, 10, 10, 10);
        fim.add(painelBotoesFim, gbc);

        return fim;
    }

    private void estilizarBotao(JButton btn, Color cor) {
        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setBackground(cor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(220, 50));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    // ==========================================
    // MÉTODOS DE CONTROLE E NAVEGAÇÃO
    // ==========================================
    public void mostrarMenu() {
        cardLayout.show(painelPrincipal, "MENU");
        setVisible(true);
    }

    public void mostrarJogo() {
        cardLayout.show(painelPrincipal, "JOGO");
    }

    public void mostrarFim(boolean venceu, int pontos) {
        if (venceu) {
            labelResultadoTitulo.setText("PARABÉNS! VOCÊ VENCEU!");
            labelResultadoTitulo.setForeground(new Color(46, 204, 113));
        } else {
            labelResultadoTitulo.setText("GAME OVER");
            labelResultadoTitulo.setForeground(new Color(231, 76, 60));
        }
        labelResultadoPontos.setText("Sua pontuação final: " + pontos);
        cardLayout.show(painelPrincipal, "FIM");
    }

    public void setJogarListener(ActionListener l) {
        btnJogar.addActionListener(l);
    }

    public void setRespostaListener(ActionListener l) {
        for (JButton btn : botoesResposta) {
            // Remove listeners antigos para evitar duplicação
            for (var al : btn.getActionListeners()) btn.removeActionListener(al);
            btn.addActionListener(l);
        }
    }

    public void setFimDeJogoListeners(ActionListener tentarNovamente, ActionListener sair) {
        // Remove listeners antigos
        for (var al : btnTentarNovamente.getActionListeners()) btnTentarNovamente.removeActionListener(al);
        for (var al : btnSair.getActionListeners()) btnSair.removeActionListener(al);

        btnTentarNovamente.addActionListener(tentarNovamente);
        btnSair.addActionListener(sair);
    }

    public void atualizarPergunta(Pergunta p) {
        labelPergunta.setText("<html><center>" + p.getPergunta() + "</center></html>");
        labelDificuldade.setText("Nível: " + p.getDificuldade());
        String[] respostas = p.getRespostas();
        for (int i = 0; i < botoesResposta.length; i++) {
            if (i < respostas.length) {
                botoesResposta[i].setText(respostas[i]);
                botoesResposta[i].setEnabled(true);
            }
        }
    }

    public void atualizarPontuacao(int pontos) {
        labelPontuacao.setText("Pontuação: " + pontos);
    }

    // ==========================================
    // CLASSE PARA O FUNDO COM IMAGEM
    // ==========================================
    private class PainelComFundo extends JPanel {
        private Image imagemFundo;

        public PainelComFundo(String caminhoImagem, LayoutManager layout) {
            super(layout);
            try {
                imagemFundo = new ImageIcon(caminhoImagem).getImage();
            } catch (Exception e) {
                System.err.println("Erro ao carregar imagem: " + caminhoImagem);
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (imagemFundo != null) {
                g.drawImage(imagemFundo, 0, 0, getWidth(), getHeight(), this);
            } else {
                g.setColor(new Color(100, 149, 237));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        }
    }
}