/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.utils;

import com.mycompany.model.Classe;
import com.mycompany.model.Tipo;
import com.mycompany.dao.UsuarioDAO;
import com.mycompany.model.Disciplina;
import java.util.Arrays;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 *
 * @author llsfj
 */
public class Metodos {
    UsuarioDAO usuarioDao = new UsuarioDAO();
    
    ////Método para criar a caixinha de texto explicando os campos quando passa o mouse por cima (Tela de login)
    public void toolTipsLogin(JLabel lblUsuario, JLabel lblSenha) {
        lblUsuario.setToolTipText("Por favor insira o usuário que lhe foi informado para login");
        lblSenha.setToolTipText("Por favor insira a senha que lhe foi informada para login");
    };
    
    //Método para criar a caixinha de texto explicando os campos quando passa o mouse por cima (Tela do conteúdo)
    public void toolTipsInformacao(JLabel lblLink, JLabel lblTipo, JLabel lblClasse) {
        lblLink.setToolTipText("Aqui você irá inserir o link para o conteúdo indicado");
        lblTipo.setToolTipText("Aqui você irá inserir o tipo de conteúdo que você estará indicando para o aluno");
        lblClasse.setToolTipText("Aqui você irá inserir a qual nível de classe você acha que esse assunto deva ser recomendado");
    };
    
    public void preencherCmbDisciplina(JComboBox<String> cmbDisciplina) {
        List<String> disciplinas = Arrays.stream(Disciplina.values())
                .map(Enum::toString)
                .toList();
        for (String disciplina : disciplinas) {
            cmbDisciplina.addItem(disciplina);
        }
    }
    
    //Método para preencher o comboBox de tipo de conteúdo, de acordo com os tipos na classe ENUM Tipo
    public void preencherCmbTipo(JComboBox<String> cmbTipo){
        List<String> tipos = Arrays.stream(Tipo.values())
                .map(Enum::toString)
                .toList();
        for (int i = 0; i < tipos.size(); i++) {
            cmbTipo.addItem(tipos.get(i));
        }
    };
    
    //Método para preencher o comboBox de classes, de acordo com as classes listadas no ENUM Classe
    public void preencherCmbClasse(JComboBox<String> cmbClasse) {
        List<String> classes = Arrays.stream(Classe.values())
                .map(Enum::toString)
                .toList();
        for (int i = 0; i < classes.size(); i++) {
            cmbClasse.addItem(classes.get(i));
        }
    };
    
    // Método para limpar os campos do formulário de cadastro de conteúdo
    public void limparCampos(JTextField txtLink, JTextArea txtAreaDesc) {
        txtLink.setText("");
        txtAreaDesc.setText("");
    }
}
