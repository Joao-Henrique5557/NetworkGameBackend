package com.joaohenrique.redes.model.devices.host.util;

import com.joaohenrique.redes.model.devices.host.Host;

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

    public void executar(String comando, String operacao, List<String> args, Host proprioHost) {
        switch (comando){
            case "ipconfig":
                System.out.println("===========Executando ipconfig=================");
                System.out.println(proprioHost.interfase.getType() + proprioHost.interfase.getEnderecoFisico());
                System.out.println("       IPV4 Adress .............................. " + proprioHost.interfase.getIpv4Address());
                break;
            case "ping":
                break;
        }
    }
}
