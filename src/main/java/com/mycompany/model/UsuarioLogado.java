/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.model;

/**
 *
 * @author llsfj
 */
public class UsuarioLogado {
    private static UsuarioLogado instancia; // única instância
    private Usuario usuario; // guarda o usuário logado

    // Construtor privado -> impede criar com "new"
    private UsuarioLogado() {}

    // Retorna a instância única
    public static UsuarioLogado getInstancia() {
        if (instancia == null) {
            instancia = new UsuarioLogado();
        }
        return instancia;
    }

    // Define o usuário logado
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    // Retorna o usuário logado
    public Usuario getUsuario() {
        return usuario;
    }

    // Limpa o login (ex.: logout)
    public void limpar() {
        usuario = null;
    }
}
