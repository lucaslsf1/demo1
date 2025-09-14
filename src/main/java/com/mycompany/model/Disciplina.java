/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.model;

/**
 *
 * @author llsfj
 */
public enum Disciplina {
    PORTUGUES("Português"),
    MATEMATICA("Matemática"),
    HISTORIA("História"),
    GEOGRAFIA("Geografia"),
    FISICA("Física"),
    QUIMICA("Química"),
    INFORMATICA("Informática"),
    INGLES("Inglês");
    
    private final String descricao; 
    
    Disciplina(String descricao) {
        this.descricao = descricao;
    }
    
    @Override
    public String toString() {
        return descricao;
    }
}
