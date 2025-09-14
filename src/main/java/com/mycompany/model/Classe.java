/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.model;

/**
 *
 * @author llsfj
 */
public enum Classe {
    QUINTO("5° Ano Fundamental"),
    SEXTO("6° Ano Fundamental"),
    SETIMO("7° Ano Fundamental"),
    OITAVO("8° Ano Fundamental"),
    NONO("9° Ano Fundamental");
    
    private final String descricao;
    
    Classe(String descricao){
        this.descricao = descricao;
    }
    
    @Override
    public String toString(){
        return descricao;
    }
}
