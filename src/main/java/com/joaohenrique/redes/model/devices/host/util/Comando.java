package com.joaohenrique.redes.model.devices.host.util;

import com.joaohenrique.redes.model.devices.host.Host;
import com.joaohenrique.redes.model.redes.Interface;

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
                for (Interface interfase: proprioHost.interfases){
                    System.out.println(interfase.getType() + interfase.getEnderecoFisico());
                    System.out.println("        ipv4Address: " + interfase.getIpv4Address());
                    System.out.println(" ");
                }
                break;
            case "ping":
                break;
        }
    }
}
