package com.joaohenrique.redes.model.devices.host;

import com.joaohenrique.redes.model.devices.host.util.Aplicacao;
import com.joaohenrique.redes.model.devices.host.util.Browser;
import com.joaohenrique.redes.model.devices.host.util.Shell;
import com.joaohenrique.redes.model.redes.Interface;
import com.joaohenrique.redes.model.redes.Port;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Host {
    private String nome;
    private Scanner tc;
    private Browser browser;
    private Shell shell;
    public Interface interfase;
    private Host proprioHost;
    private int id;
    private List<Aplicacao> aplicacoes = new ArrayList<Aplicacao>();

    public Host(){
        shell = new Shell();
        browser = new Browser();
        interfase = new Interface();

        shell.setId(1);
        browser.setId(2);

        aplicacoes.add(shell);
        aplicacoes.add(browser);

        interfase.setType(Port.FASTETHERNET);

        this.proprioHost = this;
    }

    public void listarAplicacoes(){
        System.out.println("===========================");
        for (Aplicacao aplicacao : aplicacoes) {
            System.out.println(aplicacao.getNome() + "(" + aplicacao.getId() + ")");
        }
        System.out.println("===========================");
    }

    public void abrirAplicacao(Scanner tc){
        listarAplicacoes();

        System.out.print("Digite o id do aplicacao: ");
        int id = tc.nextInt();
        tc.nextLine(); // quebra de linha

        for (Aplicacao aplicacao : aplicacoes) {
            if (aplicacao.getId() == id){
                aplicacao.executar(tc, proprioHost);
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

    public void setInterfase(Interface interfase) {
        this.interfase = interfase;
    }

    public void setShell(Shell shell) {
        this.shell = shell;
    }

    public void setBrowser(Browser browser) {
        this.browser = browser;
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

    public Interface getInterfase() {
        return interfase;
    }

    public Shell getShell() {
        return shell;
    }

    public Browser getBrowser() {
        return browser;
    }

    public Scanner getTc() {
        return tc;
    }

    public String getNome() {
        return nome;
    }

    public Host getPC(){
        return this.proprioHost;
    }
}