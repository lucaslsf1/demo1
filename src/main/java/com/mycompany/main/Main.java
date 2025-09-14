/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

import com.mycompany.dao.Conexao;
import com.mycompany.dao.CriarTabelas;
import com.mycompany.telas.TelaLogin;

/**
 *
 * @author llsfj
 */
public class Main {
    
    public static void main(String[] args) {
        Conexao.criarDB();
        CriarTabelas.criarTabelas();
        TelaLogin telaLogin = new TelaLogin();
        telaLogin.setVisible(true);
    }
}
