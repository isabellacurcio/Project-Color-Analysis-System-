package models;

public class CorMunsell {
    private int id;
    private String hue;
    private int value;
    private int chroma;
    private int r;
    private int g;
    private int b;
    private double labL;
    private double labA;
    private double labB;
    private String descricao;
    private double distancia; // usada para identificar a cor mais próxima

    //  Construtor
    public CorMunsell(int id, String hue, int value, int chroma, int r, int g, int b,
                      double labL, double labA, double labB, String descricao) {
        this.id = id;
        this.hue = hue;
        this.value = value;
        this.chroma = chroma;
        this.r = r;
        this.g = g;
        this.b = b;
        this.labL = labL;
        this.labA = labA;
        this.labB = labB;
        this.descricao = descricao;
    }

    // 🔹 Getters e setters
    public int getId() {
        return id;
    }

    public String getHue() {
        return hue;
    }

    public int getValue() {
        return value;
    }

    public int getChroma() {
        return chroma;
    }

    public int getR() {
        return r;
    }

    public int getG() {
        return g;
    }

    public int getB() {
        return b;
    }

    public double getLabL() {
        return labL;
    }

    public double getLabA() {
        return labA;
    }

    public double getLabB() {
        return labB;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    @Override
    public String toString() {
        return String.format("CorMunsell{id=%d, hue=%s, value=%d, chroma=%d, L=%.2f, a=%.2f, b=%.2f, desc=%s}",
                id, hue, value, chroma, labL, labA, labB, descricao);
    }
}
