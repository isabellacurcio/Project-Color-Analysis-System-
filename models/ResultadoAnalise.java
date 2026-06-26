package models;

public class ResultadoAnalise {
    private String nomeArquivo;
    private int r, g, b;
    private String corMunsell;

    public ResultadoAnalise(String nomeArquivo, int r, int g, int b, String corMunsell) {
        this.nomeArquivo = nomeArquivo;
        this.r = r;
        this.g = g;
        this.b = b;
        this.corMunsell = corMunsell;
    }

    public void exibirResultado() {
        System.out.println(" Arquivo: " + nomeArquivo);
        System.out.println(" RGB médio: " + r + ", " + g + ", " + b);
        System.out.println("Cor Munsell: " + corMunsell);
        System.out.println("--------------------------------------------");
    }
}
