/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.model;

import com.mysql.cj.util.StringUtils;

/**
 *
 * @author llsfj
 */
public class Conteudo {
    private String link;
    private String disciplina;
    private String tipo;
    private String classe;
    private String descricao;
    private int professor_id;
    
    public Conteudo(String link, String disciplina, String tipo, String classe, String descricao, int professor_id) {
        this.link = link;
        this.disciplina = disciplina;
        this.tipo = tipo;
        this.classe = classe;
        this.descricao = descricao;
        this.professor_id = professor_id;
    }

    public String getLink() {
        return link;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public String getTipo() {
        return tipo;
    }

    public String getClasse() {
        return classe;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getProfessor_id() {
        return professor_id;
    }
    
    @Override
    public String toString() {
         return String.format(
        "Disciplina: %s<br>" +
        "Tipo do conteúdo: %s<br>" +
        "Classe recomendada: %s<br>" +
        "Descrição: %s<br>===============================================================================================<br>",
        disciplina,
        tipo,
        classe,
        descricao
    );
    }
    
    
}
