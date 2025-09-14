/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dao;

import static com.mycompany.dao.Conexao.conn;
import static com.mycompany.dao.Conexao.fecharConexao;
import com.mycompany.model.Usuario;
import java.sql.*;


/**
 *
 * @author llsfj
 */
public class UsuarioDAO {
    public Usuario autenticar(String login, String senhaDigitada) {
        String sql = "SELECT * FROM usuario WHERE login = ?";
       
        try{
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, login);
    

            try (ResultSet rs = stmt.executeQuery()) {
                while(rs.next()) {
                    String senhaBanco = rs.getString("senha");
                    if (senhaBanco.equals(senhaDigitada)); {
                       Usuario usuario = new Usuario();
                       usuario.setId(rs.getInt("id"));
                       usuario.setNome(rs.getString("nome"));
                       usuario.setLogin(rs.getString("login"));
                       usuario.setOcupacao(rs.getString("ocupacao"));
                       usuario.setSenha(rs.getString("senha"));
                       return usuario;
                    }
                }
            }
            fecharConexao(conn);
        }      
        catch(SQLException e){
            e.printStackTrace();
        }         
        return null;
    }
}
