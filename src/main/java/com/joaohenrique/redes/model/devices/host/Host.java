package com.joaohenrique.redes.model.devices.host;

import com.joaohenrique.redes.model.devices.host.enddevices.EndDevices;
import com.joaohenrique.redes.model.devices.host.util.Aplicacao;
import com.joaohenrique.redes.model.devices.host.util.Browser;
import com.joaohenrique.redes.model.devices.host.util.Shell;
import com.joaohenrique.redes.model.redes.Interface;
import com.joaohenrique.redes.model.redes.Port;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public abstract class Host {
    private String nome;
    private Scanner tc;
    private Shell shell;
    public List<Interface> interfases = new ArrayList<>();
    private Host proprioHost;
    private int id;
    private List<Aplicacao>aplicacoes = new ArrayList<Aplicacao>();

    private EndDevices endDeviceType;

    public EndDevices getEndDeviceType() {
        return endDeviceType;
    }

    public List<Interface> getInterfases() {
        return interfases;
    }

    public Shell getShell() {
        return shell;
    }

    public Host(EndDevices endDevice, int quantInterfaces) {
        // shell
        shell = new Shell();
        Browser browser = new Browser();
        aplicacoes.add(shell);
        aplicacoes.add(browser);

        // interfaces
        for (int i = 0; i < quantInterfaces; i++) {
            Interface interfase = new Interface();
            interfase.setType(Port.FASTETHERNET);
            this.interfases.add(interfase);
        }

        this.proprioHost = this;

        this.endDeviceType = endDevice;
    }

    public void listarAplicacoes(){
        System.out.println("===========================");
        for (Aplicacao aplicacao : aplicacoes) {
            System.out.println(aplicacao.getNome() + "(" + aplicacao.getId() + "): installed? " + aplicacao.getIsInstalled());
        }
        System.out.println("===========================");
    }

    public void abrirAplicacao(Scanner tc){
        System.out.print("Digite o id do aplicacao: ");
        int id = tc.nextInt();
        tc.nextLine(); // quebra de linha

        for (Aplicacao aplicacao : aplicacoes) {
            if (aplicacao.getId() == id && aplicacao.getIsInstalled()) {
                aplicacao.executar(tc, proprioHost);
                break;
            } else if (aplicacao.getId() == id && aplicacao.getIsInstalled() == false) {
                System.out.println("App não instalado!");
                break;
            }
        }
    }

    public void instalarAplicacao(Scanner tc){

        for (Aplicacao aplicacao : aplicacoes) {
            if (aplicacao.getIsInstalled() == false) {
                System.out.println("Você pode instalar: " + aplicacao.getNome() + "(" + aplicacao.getId() + ")");
            }
        }

        Boolean resposta1 = true;
        while (resposta1){
            System.out.print("Deseja instalar algum? ");
            String resposta2 =  tc.nextLine();
            if (resposta2.equals("1") && aplicacoes.get(Integer.parseInt(resposta2)).getIsInstalled() == false && proprioHost.getEndDeviceType() == EndDevices.DESKTOP ) {
                Browser browser = new Browser();
                aplicacoes.get(Integer.parseInt(resposta2)).setIsInstalled(true);
                System.out.println(browser.getNome() + " instalado.");
            } else if (resposta2.equals("q")) {
                resposta1 = false;
            }
        }
    }

    public void setAplicacoes(List<Aplicacao> aplicacoes) {
        this.aplicacoes = aplicacoes;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setProprioPc(Host proprioHost) {
        this.proprioHost = proprioHost;
    }


    public void setTc(Scanner tc) {
        this.tc = tc;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Aplicacao> getAplicacoes() {
        return aplicacoes;
    }

    public int getId() {
        return id;
    }

    public Host getProprioPc() {
        return proprioHost;
    }

    public Scanner getTc() {
        return tc;
    }

    public String getNome() {
        return nome;
    }
}