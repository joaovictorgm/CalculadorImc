package com.example.dtos;

public class ImcResponseDTO {
    private double imc;
    private String classificacao;

    public String getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(String classificao) {
        this.classificacao = classificao;
    }

    public double getImc() {
        return imc;
    }

    public void setImc(double resultado) {
        this.imc = resultado;
    }

}
