package gui;

import models.CorMunsell;
import models.GeoInterpretacao;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class JanelaTop3Cores extends JDialog {

    public JanelaTop3Cores(List<GeoInterpretacao> interpretacoes) {
        super((Frame) null, "Top 3 Cores Mais Próximas", true);

        setLayout(new BorderLayout(10, 10));

        JPanel painelLista = new JPanel(new GridLayout(Math.max(1, interpretacoes.size()), 1, 8, 8));
        painelLista.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        for (GeoInterpretacao geo : interpretacoes) {
            painelLista.add(criarCardInterpretacao(geo));
        }

        add(new JScrollPane(
                painelLista,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER
        ), BorderLayout.CENTER);

        JButton fechar = new JButton("Fechar");
        fechar.addActionListener(e -> dispose());

        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rodape.add(fechar);

        add(rodape, BorderLayout.SOUTH);

        setSize(520, Math.min(140 + interpretacoes.size() * 160, 650));
        setLocationRelativeTo(null);
    }

    private JPanel criarCardInterpretacao(GeoInterpretacao geo) {

        CorMunsell cor = geo.getCor();

        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        card.setBackground(Color.WHITE);

        int r = safeRgb(cor.getR());
        int g = safeRgb(cor.getG());
        int b = safeRgb(cor.getB());

        JPanel amostra = new JPanel();
        amostra.setPreferredSize(new Dimension(90, 90));
        amostra.setBackground(new Color(r, g, b));
        amostra.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        JLabel lbl = new JLabel(
                "<html>" +
                        "<b>Munsell:</b> " + cor.getHue() + " " +
                        cor.getValue() + "/" + cor.getChroma() + "<br>" +
                        "<b>Distância:</b> " + String.format("%.4f", geo.getDistancia()) + "<br>" +
                        "<b>RGB:</b> " + r + ", " + g + ", " + b + "<br><br>" +
                        "<b>Minerais:</b> " + textoOuPadrao(geo.getMineraisAssociados()) + "<br>" +
                        "<b>Rochas:</b> " + textoOuPadrao(geo.getPossiveisRochas()) + "<br>" +
                        "<b>Ambiente:</b> " + textoOuPadrao(geo.getAmbienteGeologico()) + "<br>" +
                        "<b>Obs:</b> " + textoOuPadrao(geo.getObservacao()) +
                        "</html>"
        );

        lbl.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        card.add(amostra, BorderLayout.WEST);
        card.add(lbl, BorderLayout.CENTER);

        return card;
    }

    private String textoOuPadrao(String s) {
        return (s == null || s.isBlank()) ? "Não informado" : s;
    }



    private int safeRgb(Integer v) {
        if (v == null) return 0;
        return Math.max(0, Math.min(255, v));
    }
}
