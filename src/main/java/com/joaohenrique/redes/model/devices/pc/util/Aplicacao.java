package com.joaohenrique.redes.model.devices.pc.util;

import com.joaohenrique.redes.model.devices.pc.PC;

import java.util.Scanner;

public abstract class Aplicacao {
    private String nome;
    private int id;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public void executar(Scanner tc, PC proprioPc){
        System.out.println("Executando " + this.getNome());
    }
}