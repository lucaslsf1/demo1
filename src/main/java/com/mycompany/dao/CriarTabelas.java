/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dao;

import java.sql.*;

/**
 *
 * @author llsfj
 */
public class CriarTabelas {
    public static void criarTabelas() {
        
        String sqlUsuario = """
                CREATE TABLE IF NOT EXISTS usuario (
                    id INTEGER PRIMARY KEY AUTO_INCREMENT,
                    nome TEXT NOT NULL,
                    login TEXT UNIQUE NOT NULL,
                    senha TEXT NOT NULL,
                    ocupacao TEXT NOT NULL CHECK(ocupacao IN('PROFESSOR', 'ALUNO'))
                                    );
                                """;
            
            String sqlConteudo = """
                CREATE TABLE IF NOT EXISTS conteudo (
                    id INTEGER PRIMARY KEY AUTO_INCREMENT,
                    link TEXT NOT NULL,
                    tipo TEXT NOT NULL,
                    classe TEXT NOT NULL,
                    descricao TEXT,
                    professor_id INTEGER NOT NULL,
                    FOREIGN KEY (professor_id) REFERENCES usuario(id)
                                    );
                                 """;
        
        try {
            Connection conexao  = null;
            conexao = Conexao.conectar();
            Statement stmt = conexao.createStatement();
            stmt.execute(sqlUsuario);
            stmt.execute(sqlConteudo);
            
            Conexao.fecharConexao(conexao);
        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco de dados: " + e.getMessage());
        } 
    }
}
