import javax.swing.*;
import java.awt.*;

// 1. A palavra-chave 'abstract' define que esta classe é um modelo
public abstract class PainelBase extends JPanel {
    private Image imagemFundo;

    public PainelBase(String caminhoImagem, LayoutManager layout) {
        super(layout);
        carregarImagem(caminhoImagem);
        // 2. Chamamos o método abstrato aqui. Quem herdar vai decidir o que ele faz.
        montarTela();
    }

    private void carregarImagem(String caminho) {
        try {
            this.imagemFundo = new ImageIcon(caminho).getImage();
        } catch (Exception e) {
            System.err.println("Erro ao carregar imagem: " + caminho);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (imagemFundo != null) {
            g.drawImage(imagemFundo, 0, 0, getWidth(), getHeight(), this);
        } else {
            // Fundo padrão caso a imagem falhe
            g.setColor(new Color(100, 149, 237));
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    // 3. Método Abstrato: NÃO tem corpo (código).
    // Obriga as classes filhas a implementarem sua própria versão.
    protected abstract void montarTela();
}