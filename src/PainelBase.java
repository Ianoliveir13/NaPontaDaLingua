import javax.swing.*;
import java.awt.*;

public abstract class PainelBase extends JPanel {
    private Image imagemFundo;

    public PainelBase(String caminhoImagem, LayoutManager layout) {
        super(layout);
        carregarImagem(caminhoImagem);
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

    protected abstract void montarTela();
}