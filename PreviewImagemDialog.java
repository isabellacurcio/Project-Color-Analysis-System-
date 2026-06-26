package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class PreviewImagemDialog extends JDialog {

    public PreviewImagemDialog(Frame owner, Image imagemOriginal) {
        super(owner, "Pré-visualização da Imagem", true); // modal

        setSize(500, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Painel que mostra a imagem
        JLabel lblImagem = new JLabel(new ImageIcon(imagemOriginal));
        lblImagem.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblImagem, BorderLayout.CENTER);

        JLabel lblInstrucao = new JLabel("Pressione ENTER para continuar", SwingConstants.CENTER);
        add(lblInstrucao, BorderLayout.SOUTH);

        // Key listener para detectar ENTER
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    dispose();
                }
            }
        });

        //  para a janela pegar foco e receber ENTER
        setFocusable(true);
        requestFocusInWindow();
    }
}
