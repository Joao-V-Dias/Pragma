package com.joao.Pragma_System.models;

public class TermoComplexo {
    private String termo;
    private String explicacao;

    public TermoComplexo() {
    }

    public TermoComplexo(String termo, String explicacao) {
        this.termo = termo;
        this.explicacao = explicacao;
    }

    public String getTermo() {
        return termo;
    }

    public void setTermo(String termo) {
        this.termo = termo;
    }

    public String getExplicacao() {
        return explicacao;
    }

    public void setExplicacao(String explicacao) {
        this.explicacao = explicacao;
    }
}
