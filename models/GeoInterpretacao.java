package models;

public class GeoInterpretacao {
    private CorMunsell cor;
    private double distancia;

    private String mineraisAssociados;
    private String possiveisRochas;
    private String ambienteGeologico;
    private String observacao;


    public void setMineraisAssociados(String mineraisAssociados) {
        this.mineraisAssociados = mineraisAssociados;
    }


    public void setPossiveisRochas(String possiveisRochas) {
        this.possiveisRochas = possiveisRochas;
    }

    public void setAmbienteGeologico(String ambienteGeologico) {
        this.ambienteGeologico = ambienteGeologico;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public void setCor(CorMunsell cor) {
        this.cor = cor;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }


    public CorMunsell getCor(){
        return cor;
    }

    public double getDistancia() {
        return distancia;
    }

    public String getMineraisAssociados(){
        return mineraisAssociados;
    }

    public String getPossiveisRochas(){
        return possiveisRochas;
    }

    public String getAmbienteGeologico(){
        return ambienteGeologico;
    }

    public String getObservacao(){
        return observacao;
    }








}
