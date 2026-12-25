package com.joaohenrique.redes.model;

public class User {
    private String nome;
    private String email; // chave primaria
    private int dinheiro;
    private String senha;

    public User(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }
}
