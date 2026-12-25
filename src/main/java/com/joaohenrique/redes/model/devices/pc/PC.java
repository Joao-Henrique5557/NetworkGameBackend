package com.joaohenrique.redes.model.devices.pc;

import com.joaohenrique.redes.model.devices.pc.util.Aplicacao;
import com.joaohenrique.redes.model.devices.pc.util.Browser;
import com.joaohenrique.redes.model.devices.pc.util.Shell;
import com.joaohenrique.redes.model.redes.Interface;
import com.joaohenrique.redes.model.redes.Port;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PC {
    private String nome;
    private Scanner tc;
    private Browser browser;
    private Shell shell;
    public Interface interfase;
    private PC proprioPc;

    private List<Aplicacao> aplicacoes = new ArrayList<Aplicacao>();

    public PC(){
        shell = new Shell();
        browser = new Browser();
        interfase = new Interface();

        shell.setId(1);
        browser.setId(2);

        aplicacoes.add(shell);
        aplicacoes.add(browser);

        interfase.setType(Port.FASTETHERNET);

        this.proprioPc = this;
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
                aplicacao.executar(tc, proprioPc);
            }
        }
    }

    public PC getPC(){
        return this.proprioPc;
    }
}