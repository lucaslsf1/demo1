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
public class Conexao {
    private static final String URL = "jdbc:mysql://localhost:3306";
    private static final String USUARIO = "root";
    private static final String SENHA = "";
    private static final String DATABASE_NAME = "demo1";
    private static final String URL_FINAL = URL + "/" + DATABASE_NAME; 
    static Connection conn = null;
    static Statement statement = null;
    
    public static void criarDB() {
            try{
            String sqlDBCreation = "CREATE DATABASE IF NOT EXISTS " +  DATABASE_NAME;

            conn = DriverManager.getConnection(URL, USUARIO, SENHA);
            statement = conn.createStatement();
            statement.executeUpdate(sqlDBCreation);
        } catch (SQLException e) {
            System.err.println("Erro SQL ao criar o banco de dados.");
            e.printStackTrace();
        } finally {
                try {
                     if(statement != null) {
                    statement.close();
                }
                if(conn != null) {
                    conn.close();
                    System.out.println("Conexão MySQL fechada,");
                }
            } catch (SQLException e) {
                System.err.println("Erro ao fechar a conexão.");
                e.printStackTrace();
            }
        }
    }
    
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL_FINAL, USUARIO, SENHA);
    }
    
    public static void fecharConexao(Connection conexao) {
        if(conexao != null) {
            try {
                conexao.close();
                System.out.println("Conexão com o MySQL fechada!");
            } catch (SQLException e) {
                System.err.println("Erro ao fechar a conexão: " + e.getMessage());
            } 
        }
    }
}
