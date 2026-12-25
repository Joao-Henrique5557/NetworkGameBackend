package com.joaohenrique.redes.model.devices.pc.util;

import com.joaohenrique.redes.model.devices.pc.PC;

import java.util.List;

public class Comando {
    private String nome;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Comando(String nome) {
        this.nome = nome;
    }

    public void executar(String comando, String operacao, List<String> args, PC proprioPc) {
        switch (comando){
            case "ipconfig":
                System.out.println("===========Executando ipconfig=================");
                System.out.println(proprioPc.interfase.getType() + proprioPc.interfase.getEnderecoFisico());
                System.out.println("       IPV4 Adress .............................. " + proprioPc.interfase.getIpv4Address());
                break;
            case "ping":
                break;
        }
    }
}
