/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dao;


import static com.mycompany.dao.Conexao.fecharConexao;
import com.mycompany.model.Conteudo;
import com.mycompany.model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author llsfj
 */
public class ConteudoDAO {
    public void inserir(Conteudo conteudo) {
        String sql = "INSERT INTO `conteudo`(`link`, `disciplina`,`tipo`, `classe`,`descricao`, `professor_id`) VALUES (?,?,?,?,?,?)";
        
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, conteudo.getLink());
            stmt.setString(2, conteudo.getDisciplina());
            stmt.setString(3, conteudo.getTipo());
            stmt.setString(4, conteudo.getClasse());
            stmt.setString(5, conteudo.getDescricao());
            stmt.setInt(6, conteudo.getProfessor_id());
            
            stmt.executeUpdate();
            System.out.println("Conteúdo inserido com sucesso!");
            fecharConexao(conn);
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public List<Conteudo> listarPortugues(){
        List<Conteudo> lista = new ArrayList<>();
        String sql = "SELECT * FROM `conteudo` WHERE `disciplina` = ?";
        
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "Português");
            stmt.execute();
            
            try (ResultSet rs = stmt.executeQuery()) {
                while(rs.next()) {
                       Conteudo conteudo = new Conteudo(
                               rs.getString("link"), 
                               rs.getString("disciplina"),
                               rs.getString("tipo"),
                               rs.getString("classe"),
                               rs.getString("descricao"),
                               rs.getInt("professor_id"));
                       
                       lista.add(conteudo);
                }
            }
            fecharConexao(conn);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    public List<Conteudo> listarMatematica(){
        List<Conteudo> lista = new ArrayList<>();
        String sql = "SELECT * FROM `conteudo` WHERE `disciplina` = ?";
        
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "Matemática");
            stmt.execute();
            
            try (ResultSet rs = stmt.executeQuery()) {
                while(rs.next()) {
                       Conteudo conteudo = new Conteudo(
                               rs.getString("link"), 
                               rs.getString("disciplina"),
                               rs.getString("tipo"),
                               rs.getString("classe"),
                               rs.getString("descricao"),
                               rs.getInt("professor_id"));
                       
                       lista.add(conteudo);
                }
            }
            fecharConexao(conn);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    public List<Conteudo> listarHistoria(){
        List<Conteudo> lista = new ArrayList<>();
        String sql = "SELECT * FROM `conteudo` WHERE `disciplina` = ?";
        
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "História");
            stmt.execute();
            
            try (ResultSet rs = stmt.executeQuery()) {
                while(rs.next()) {
                       Conteudo conteudo = new Conteudo(
                               rs.getString("link"), 
                               rs.getString("disciplina"),
                               rs.getString("tipo"),
                               rs.getString("classe"),
                               rs.getString("descricao"),
                               rs.getInt("professor_id"));
                       
                       lista.add(conteudo);
                }
            }
            fecharConexao(conn);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    public List<Conteudo> listarGeografia(){
        List<Conteudo> lista = new ArrayList<>();
        String sql = "SELECT * FROM `conteudo` WHERE `disciplina` = ?";
        
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "Geografia");
            stmt.execute();
            
            try (ResultSet rs = stmt.executeQuery()) {
                while(rs.next()) {
                       Conteudo conteudo = new Conteudo(
                               rs.getString("link"), 
                               rs.getString("disciplina"),
                               rs.getString("tipo"),
                               rs.getString("classe"),
                               rs.getString("descricao"),
                               rs.getInt("professor_id"));
                       
                       lista.add(conteudo);
                }
            }
            fecharConexao(conn);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    public List<Conteudo> listarFisica(){
        List<Conteudo> lista = new ArrayList<>();
        String sql = "SELECT * FROM `conteudo` WHERE `disciplina` = ?";
        
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "Física");
            stmt.execute();
            
            try (ResultSet rs = stmt.executeQuery()) {
                while(rs.next()) {
                       Conteudo conteudo = new Conteudo(
                               rs.getString("link"), 
                               rs.getString("disciplina"),
                               rs.getString("tipo"),
                               rs.getString("classe"),
                               rs.getString("descricao"),
                               rs.getInt("professor_id"));
                       
                       lista.add(conteudo);
                }
            }
            fecharConexao(conn);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    public List<Conteudo> listarQuimica(){
        List<Conteudo> lista = new ArrayList<>();
        String sql = "SELECT * FROM `conteudo` WHERE `disciplina` = ?";
        
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "Química");
            stmt.execute();
            
            try (ResultSet rs = stmt.executeQuery()) {
                while(rs.next()) {
                       Conteudo conteudo = new Conteudo(
                               rs.getString("link"), 
                               rs.getString("disciplina"),
                               rs.getString("tipo"),
                               rs.getString("classe"),
                               rs.getString("descricao"),
                               rs.getInt("professor_id"));
                       
                       lista.add(conteudo);
                }
            }
            fecharConexao(conn);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    public List<Conteudo> listarInformatica(){
        List<Conteudo> lista = new ArrayList<>();
        String sql = "SELECT * FROM `conteudo` WHERE `disciplina` = ?";
        
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "Informática");
            stmt.execute();
            
            try (ResultSet rs = stmt.executeQuery()) {
                while(rs.next()) {
                       Conteudo conteudo = new Conteudo(
                               rs.getString("link"), 
                               rs.getString("disciplina"),
                               rs.getString("tipo"),
                               rs.getString("classe"),
                               rs.getString("descricao"),
                               rs.getInt("professor_id"));
                       
                       lista.add(conteudo);
                }
            }
            fecharConexao(conn);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    public List<Conteudo> listarIngles(){
        List<Conteudo> lista = new ArrayList<>();
        String sql = "SELECT * FROM `conteudo` WHERE `disciplina` = ?";
        
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "Inglês");
            stmt.execute();
            
            try (ResultSet rs = stmt.executeQuery()) {
                while(rs.next()) {
                       Conteudo conteudo = new Conteudo(
                               rs.getString("link"), 
                               rs.getString("disciplina"),
                               rs.getString("tipo"),
                               rs.getString("classe"),
                               rs.getString("descricao"),
                               rs.getInt("professor_id"));
                       
                       lista.add(conteudo);
                }
            }
            fecharConexao(conn);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
