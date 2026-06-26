package services;

import models.CorMunsell;
import models.GeoInterpretacao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ConsultaCores {

    /**
     * Fazendo consulta de cores no banco
     */
    public static java.util.List<GeoInterpretacao> buscarTop3CoresMaisProximas(double L, double A, double B) {

        String sql = """
                    SELECT id, hue, value, chroma,
                           rgb_r, rgb_g, rgb_b,
                           lab_l, lab_a, lab_b,
                           descricao,
                           sqrt(
                                pow(lab_l - ?, 2) +
                                pow(lab_a - ?, 2) +
                                pow(lab_b - ?, 2)
                           ) AS distancia
                    FROM munsell.tabela_munsell
                    ORDER BY distancia ASC
                    LIMIT 3;
                """;

        java.util.List<GeoInterpretacao> lista = new java.util.ArrayList<>();

        try (Connection conn = ConexaoPostgres.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, L);
            stmt.setDouble(2, A);
            stmt.setDouble(3, B);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                GeoInterpretacao geo= new GeoInterpretacao();


                CorMunsell cor = new CorMunsell(
                        rs.getInt("id"),
                        rs.getString("hue"),
                        rs.getInt("value"),
                        rs.getInt("chroma"),
                        rs.getInt("rgb_r"),
                        rs.getInt("rgb_g"),
                        rs.getInt("rgb_b"),
                        rs.getDouble("lab_l"),
                        rs.getDouble("lab_a"),
                        rs.getDouble("lab_b"),
                        rs.getString("descricao")
                );

                //double distancia= rs.getDouble("distancia");


                geo.setCor(cor);
                geo.setDistancia(rs.getDouble("distancia"));

                geo.setMineraisAssociados("minerais_associados");
                geo.setPossiveisRochas("possiveis_rochas");
                geo.setAmbienteGeologico("ambiente_geologico");
                geo.setObservacao("observacao");


                lista.add(geo);
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Erro ao consultar banco!");
        }

        return lista;

    }
    public static List<GeoInterpretacao> buscarTop3CoresComInterpretacao(double L, double A, double B){
        List<GeoInterpretacao> resultados= new ArrayList<>();

        String sql = """
                    SELECT
                                t.id,
                                t.hue,
                                t.value,
                                t.chroma,
                                t.rgb_r,
                                t.rgb_g,
                                t.rgb_b,
                                t.descricao,
                                t.lab_l,
                                t.lab_a,
                                t.lab_b,
                
                                i.minerais_associados,
                                i.possiveis_rochas,
                                i.ambiente_geologico,
                                i.observacao,
                
                                SQRT(
                                    POWER(t.lab_l - ?, 2) +
                                    POWER(t.lab_a - ?, 2) +
                                    POWER(t.lab_b - ?, 2)
                                ) AS distancia
                
                            FROM tabela_munsell t
                            LEFT JOIN munsell_interpretacao i
                                ON t.hue = i.hue
                               AND t.value BETWEEN i.value_min AND i.value_max
                               AND t.chroma BETWEEN i.chroma_min AND i.chroma_max
                
                            ORDER BY distancia
                            LIMIT 10;
                
        """;
        try (Connection conn = ConexaoPostgres.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1,L);
            ps.setDouble(2,A);
            ps.setDouble(3,B);


            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                // CorMunsell
                CorMunsell cor = new CorMunsell(
                        rs.getInt("id"),
                        rs.getString("hue"),
                        rs.getInt("value"),
                        rs.getInt("chroma"),
                        rs.getInt("rgb_r"),
                        rs.getInt("rgb_g"),
                        rs.getInt("rgb_b"),
                        rs.getDouble("lab_l"),
                        rs.getDouble("lab_a"),
                        rs.getDouble("lab_b"),
                        rs.getString("descricao")
                );

                //GeoInterpretacao
                GeoInterpretacao geo = new GeoInterpretacao();
                geo.setCor(cor);
                geo.setDistancia(rs.getDouble("distancia"));
                geo.setMineraisAssociados(rs.getString("minerais_associados"));
                geo.setPossiveisRochas(rs.getString("possiveis_rochas"));
                geo.setAmbienteGeologico(rs.getString("ambiente_geologico"));
                geo.setObservacao(rs.getString("observacao"));

                resultados.add(geo);


            }



        } catch (Exception e) {
            e.printStackTrace();
        }

        List<GeoInterpretacao> top3 = new ArrayList<>();
        Set<String> coresUsadas = new HashSet<>();

        for (GeoInterpretacao geo : resultados) {

            CorMunsell cor = geo.getCor();

            String chave = cor.getHue() + "-" + cor.getValue() + "-" + cor.getChroma();

            if (!coresUsadas.contains(chave)) {
                top3.add(geo);
                coresUsadas.add(chave);
            }

            if (top3.size() == 3) break;
        }


        System.out.println("Total retornado: " + resultados.size());





        return top3;






    }


}
