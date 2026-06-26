package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class JanelaPreviewImagem extends JFrame {

    public JanelaPreviewImagem(Image imagemOriginal, Runnable aoContinuar) {

        setTitle("Pré-visualização da Imagem");
        setSize(700, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());
        setAlwaysOnTop(true);

        // Painel que desenha a imagem original
        JPanel painelImagem = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                // Centraliza a imagem
                int x = (getWidth() - imagemOriginal.getWidth(null)) / 2;
                int y = (getHeight() - imagemOriginal.getHeight(null)) / 2;

                g.drawImage(imagemOriginal, x, y, null);
            }
        };
        add(painelImagem, BorderLayout.CENTER);

        // Mensagem inferior
        JLabel lblMensagem = new JLabel("Aperte ENTER para continuar", SwingConstants.CENTER);
        lblMensagem.setFont(new Font("Arial", Font.BOLD, 16));
        lblMensagem.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblMensagem, BorderLayout.SOUTH);

        // Listener para pressionar ENTER
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    dispose();          // Fecha a janela
                    aoContinuar.run();  // Executa o próximo passo
                }
            }
        });

        setFocusable(true);
        requestFocusInWindow();
    }
}
