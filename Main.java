package gui;

import utils.OpenCVLoader;

import static gui.ViewerComMira.abrirComPreview;

public class Main {
    public static void main(String[] args) {

        // Caminho da imagem
        String caminho = "D:/VizLab-projeto independente/analise-rocha/src/main/java/imagens/amostra4.png";

        OpenCVLoader.carregar();
        abrirComPreview(caminho);

    }


}


