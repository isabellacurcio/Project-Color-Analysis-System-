package utils;

import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.opencv_core.Mat;
import org.bytedeco.opencv.opencv_core.MatVector;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.global.opencv_imgcodecs;

public class AnalisadorImagem {

    /**
     * Calcula a média LAB da imagem (após normalização).
     */
    public static double[] calcularMediaLab(String caminhoImagem) {

        // 1) Normaliza — agora chamando corretamente
        String caminhoNormalizada = NormalizadorImagem.normalizarImagem(caminhoImagem);

        if (caminhoNormalizada == null) {
            System.err.println("Erro ao normalizar imagem.");
            return null;
        }

        // 2) Carrega Mat normalizada
        Mat matNormalizada = opencv_imgcodecs.imread(caminhoNormalizada);

        if (matNormalizada == null || matNormalizada.empty()) {
            System.err.println("Erro ao carregar imagem normalizada no OpenCV.");
            return null;
        }

        // 3) Converter de BGR para Lab
        Mat imagemLab = new Mat();
        opencv_imgproc.cvtColor(matNormalizada, imagemLab, opencv_imgproc.COLOR_BGR2Lab);

        // 4) Separar canais
        MatVector canais = new MatVector();
        opencv_core.split(imagemLab, canais);

        double mediaL = opencv_core.mean(canais.get(0)).get(0);
        double mediaA = opencv_core.mean(canais.get(1)).get(0);
        double mediaB = opencv_core.mean(canais.get(2)).get(0);

        System.out.printf(" Médias Lab: L=%.2f, a=%.2f, b=%.2f%n", mediaL, mediaA, mediaB);
        return new double[]{ mediaL, mediaA, mediaB };
    }


    /**
     * Calcula médias RGB após normalização.
     */
    public static double[] calcularMediaRGB(String caminhoImagem) {

        // Normaliza imagem
        String caminhoNormalizada = NormalizadorImagem.normalizarImagem(caminhoImagem);

        if (caminhoNormalizada == null) {
            System.err.println("Erro ao normalizar imagem.");
            return null;
        }

        // Carrega
        Mat matNormalizada = opencv_imgcodecs.imread(caminhoNormalizada);

        if (matNormalizada == null || matNormalizada.empty()) {
            System.err.println("Erro ao carregar imagem normalizada.");
            return null;
        }

        // OpenCV usa canais invertidos (BGR)
        MatVector canais = new MatVector();
        opencv_core.split(matNormalizada, canais);

        double mediaB = opencv_core.mean(canais.get(0)).get(0);
        double mediaG = opencv_core.mean(canais.get(1)).get(0);
        double mediaR = opencv_core.mean(canais.get(2)).get(0);

        System.out.printf("🎨 Médias RGB: R=%.2f, G=%.2f, B=%.2f%n",
                mediaR, mediaG, mediaB
        );

        return new double[]{ mediaR, mediaG, mediaB };
    }

}
