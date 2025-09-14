/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.model;

/**
 *
 * @author llsfj
 */
public enum Tipo {
    LIVRO("Livro"),
    VIDEO("Vídeo"),
    ARTIGO("Artigo");
    
    private final String descricao;
    
    Tipo(String descricao) {
        this.descricao = descricao;
    }
    
    @Override
    public String toString(){
        return descricao;
    }
}
