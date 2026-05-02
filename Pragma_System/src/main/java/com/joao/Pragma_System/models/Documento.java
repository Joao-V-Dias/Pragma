package com.joao.Pragma_System.models;

import java.util.List;
import java.util.ArrayList;

public class Documento {
    private String id;
    private String textoOriginal;
    private List<TermoComplexo> termosIdentificados;

    public Documento() {
        this.termosIdentificados = new ArrayList<>();
    }

    public Documento(String id, String textoOriginal, List<TermoComplexo> termosIdentificados) {
        this.id = id;
        this.textoOriginal = textoOriginal;
        this.termosIdentificados = termosIdentificados;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTextoOriginal() {
        return textoOriginal;
    }

    public void setTextoOriginal(String textoOriginal) {
        this.textoOriginal = textoOriginal;
    }

    public List<TermoComplexo> getTermosIdentificados() {
        return termosIdentificados;
    }

    public void setTermosIdentificados(List<TermoComplexo> termosIdentificados) {
        this.termosIdentificados = termosIdentificados;
    }
}
