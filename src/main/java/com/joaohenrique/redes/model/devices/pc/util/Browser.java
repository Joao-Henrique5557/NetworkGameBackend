package com.joaohenrique.redes.model.devices.pc.util;

import com.joaohenrique.redes.model.devices.pc.PC;

import java.util.Scanner;

/**
 * Browser
 */
public class Browser extends Aplicacao {
    public Browser(){
        setNome("Browser");
    }

    @Override
    public void executar(Scanner tc,  PC proprioPc){
        System.out.print("http://");
        String endereco = tc.nextLine();
        pesquisar(endereco);
    }

    private void pesquisar(String endereco){

    }
}