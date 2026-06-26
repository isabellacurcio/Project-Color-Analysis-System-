package utils;

import models.CorMunsell;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RelatorioCSV {

    //  pasta "resultados"
    private static final String PASTA_RESULTADOS = "resultados";
    private static final String ARQUIVO = PASTA_RESULTADOS + File.separator + "analises_resultado.csv";

    // Cabeçalho inicial
    public static void escreverCabecalho() {
        try {
            File pasta = new File(PASTA_RESULTADOS);
            if (!pasta.exists()) {
                pasta.mkdirs(); // cria a pasta se não existir
                System.out.println("Pasta 'resultados' criada com sucesso!");
            }

            File file = new File(ARQUIVO);
            if (!file.exists()) {
                try (FileWriter writer = new FileWriter(file)) {
                    writer.append("DataHora,Imagem,RGB_R,RGB_G,RGB_B,Lab_L,Lab_A,Lab_B,Hue,Value,Chroma,Descricao,Distancia\n");
                    System.out.println(" Arquivo criado e cabeçalho escrito em: " + file.getAbsolutePath());
                }
            }
        } catch (IOException e) {
            System.out.println(" Erro ao escrever cabeçalho: " + e.getMessage());
        }
    }

    // Salvar uma análise
    public static void salvarAnalise(String nomeImagem, int r, int g, int b, CorMunsell cor) {
        try {
            File pasta = new File(PASTA_RESULTADOS);
            if (!pasta.exists()) {
                pasta.mkdirs();
            }

            File file = new File(ARQUIVO);
            try (FileWriter writer = new FileWriter(file, true)) {
                String dataHora = LocalDateTime.now()
                        .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

                writer.append(String.format(
                        "%s,%s,%d,%d,%d,%.2f,%.2f,%.2f,%s,%d,%d,%s,%.2f%n",
                        dataHora,
                        nomeImagem,
                        r, g, b,
                        cor.getLabL(), cor.getLabA(), cor.getLabB(),
                        cor.getHue(), cor.getValue(), cor.getChroma(),
                        cor.getDescricao(), cor.getDistancia()
                ));
            }

            System.out.println(" Análise salva em: " + new File(ARQUIVO).getAbsolutePath());

        } catch (IOException e) {
            System.out.println("Erro ao salvar análise: " + e.getMessage());
        }
    }
}
