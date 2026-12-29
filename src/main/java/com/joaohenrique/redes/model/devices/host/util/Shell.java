package com.joaohenrique.redes.model.devices.host.util;

import com.joaohenrique.redes.model.devices.host.Host;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Shell
 */
public class Shell extends Aplicacao {
    private final List<Comando> COMANDOS = new ArrayList<Comando>(List.of(new Comando("ping"), new Comando("ipconfig")));
    public Shell(){
        setNome("Shell");
        setId(0);
        setIsInstalled(true);
    }

    @Override
    public void executar(Scanner tc,  Host proprioHost){
        Boolean isRunning = true;
        String comamd = "";
        String flags = "";
        List<String> args = new ArrayList<>();

        System.out.println("Abrindo o Shell...");
        System.out.println("Digite q para sair do programa.");

        while(isRunning) {
            System.out.print("Digite um comando# ");
            comamd = tc.nextLine();
            System.out.print("Digite um/umas flags# ");
            flags = tc.nextLine();
            System.out.print("Digite um argumento# ");
            args.add(tc.nextLine());

            if (comamd.equals("q")) {
                isRunning = false;
            } else {
                for(Comando comando: COMANDOS) {
                    if (comando.getNome().equals(comamd)) {
                        comando.executar(comando.getNome(), flags, args, proprioHost);
                        isRunning = false;
                    }
                }
            }
        }
    }
}