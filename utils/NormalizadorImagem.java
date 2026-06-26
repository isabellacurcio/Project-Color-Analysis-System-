package utils;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class NormalizadorImagem {

    /**
     * Normaliza brilho/nitidez e salva a imagem normalizada.
     * Retorna o caminho da imagem normalizada.
     */
    public static String normalizarImagem(String caminhoOriginal) {
        try {
            BufferedImage img = ImageIO.read(new File(caminhoOriginal));
            if (img == null) return null;

            // 1️⃣ Converte para tipo com canal RGB
            BufferedImage nova = new BufferedImage(
                    img.getWidth(),
                    img.getHeight(),
                    BufferedImage.TYPE_INT_RGB
            );

            Graphics2D g = nova.createGraphics();
            g.drawImage(img, 0, 0, null);
            g.dispose();

            // 2️⃣ Aplica normalização simples (brilho/contraste)
            for (int x = 0; x < nova.getWidth(); x++) {
                for (int y = 0; y < nova.getHeight(); y++) {

                    Color c = new Color(nova.getRGB(x, y));

                    int r = clamp((int) (c.getRed() * 1.10 + 5));
                    int gC = clamp((int) (c.getGreen() * 1.10 + 5));
                    int b = clamp((int) (c.getBlue() * 1.10 + 5));

                    nova.setRGB(x, y, new Color(r, gC, b).getRGB());
                }
            }

            // 3️⃣ Define o caminho de saída
            File pasta = new File("src/main/java/gui/imagensNormalizadas");
            if (!pasta.exists()) pasta.mkdirs();

            String novoCaminho =
                    "src/main/java/gui/imagensNormalizadas/normalizada_" +
                            System.currentTimeMillis() + ".png";

            ImageIO.write(nova, "png", new File(novoCaminho));

            return novoCaminho;

        } catch (Exception e) {
            System.out.println("Erro ao normalizar imagem: " + e.getMessage());
            return null;
        }
    }

    private static int clamp(int v) {
        return Math.max(0, Math.min(255, v));
    }
}
