package utils;

public class ColorConverter {

    // Converte RGB (0–255) para CIELAB (L*, a*, b*)
    public static double[] rgbToLab(int r, int g, int b) {
        // Normaliza os valores RGB para [0, 1]
        double rNorm = r / 255.0;
        double gNorm = g / 255.0;
        double bNorm = b / 255.0;

        // Correção gama (sRGB)
        rNorm = (rNorm > 0.04045) ? Math.pow((rNorm + 0.055) / 1.055, 2.4) : (rNorm / 12.92);
        gNorm = (gNorm > 0.04045) ? Math.pow((gNorm + 0.055) / 1.055, 2.4) : (gNorm / 12.92);
        bNorm = (bNorm > 0.04045) ? Math.pow((bNorm + 0.055) / 1.055, 2.4) : (bNorm / 12.92);

        // Converte para XYZ (matriz para D65)
        double x = (rNorm * 0.4124 + gNorm * 0.3576 + bNorm * 0.1805) * 100.0;
        double y = (rNorm * 0.2126 + gNorm * 0.7152 + bNorm * 0.0722) * 100.0;
        double z = (rNorm * 0.0193 + gNorm * 0.1192 + bNorm * 0.9505) * 100.0;

        // Normaliza pelo ponto branco D65
        x = x / 95.047;
        y = y / 100.000;
        z = z / 108.883;

        x = fLab(x);
        y = fLab(y);
        z = fLab(z);

        // Converte para Lab
        double L = (116 * y) - 16;
        double a = 500 * (x - y);
        double bVal = 200 * (y - z);

        return new double[]{L, a, bVal};
    }

    // Função auxiliar para CIELAB
    private static double fLab(double t) {
        return (t > 0.008856) ? Math.cbrt(t) : (7.787 * t + 16.0 / 116.0);
    }
}
