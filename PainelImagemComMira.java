package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

public class PainelImagemComMira extends JPanel {

    private BufferedImage imagem;
    private int miraX = -1;
    private int miraY = -1;
    private int raio = 10;

    // Interface para comunicação com o Viewer
    public interface ListenerClique {
        void aoClicar(int x, int y);
    }

    private ListenerClique listener;

    public PainelImagemComMira(BufferedImage imagem) {
        this.imagem = imagem;

        // Define o tamanho do painel igual ao tamanho da imagem
        setPreferredSize(new Dimension(imagem.getWidth(), imagem.getHeight()));

        // Captura cliques do mouse
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                miraX = e.getX();
                miraY = e.getY();

                if (listener != null)
                    listener.aoClicar(miraX, miraY);

                repaint(); // mantém a mira estática
            }
        });
    }

    // -------------------------------------------------------
    //  trocar a imagem
    // -------------------------------------------------------
    public void setImagem(BufferedImage novaImagem) {
        this.imagem = novaImagem;
        setPreferredSize(new Dimension(imagem.getWidth(), imagem.getHeight()));
        revalidate(); // atualiza tamanho no scrollpane
        repaint();
    }

    public void setListenerClique(ListenerClique l) {
        this.listener = l;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Desenha a imagem
        g.drawImage(imagem, 0, 0, null);

        // Desenha a mira apenas se já houve clique
        if (miraX != -1 && miraY != -1) {
            g.setColor(Color.RED);
            g.drawOval(miraX - raio, miraY - raio, raio * 2, raio * 2);
            g.drawLine(miraX - 20, miraY, miraX + 20, miraY);
            g.drawLine(miraX, miraY - 20, miraX, miraY + 20);
        }
    }
}
