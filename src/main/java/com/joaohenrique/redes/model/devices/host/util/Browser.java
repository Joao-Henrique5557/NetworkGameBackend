package com.joaohenrique.redes.model.devices.host.util;

import com.joaohenrique.redes.model.devices.host.Host;

import java.util.Scanner;

/**
 * Browser
 */
public class Browser extends Aplicacao {
    public Browser(){
        setNome("Browser");
    }

    @Override
    public void executar(Scanner tc,  Host proprioHost){
        System.out.print("http://");
        String endereco = tc.nextLine();
        pesquisar(endereco);
    }

    private void pesquisar(String endereco){

    }
}