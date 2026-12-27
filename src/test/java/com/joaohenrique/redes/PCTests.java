package com.joaohenrique.redes;

import com.joaohenrique.redes.model.devices.host.Host;
import com.joaohenrique.redes.model.devices.host.enddevices.Desktop;

import java.util.Scanner;

public class PCTests {
    static void main() {
        Scanner sc = new Scanner(System.in);

        Desktop desktop = new Desktop();
        desktop.listarAplicacoes();
        //desktop.abrirAplicacao(sc);


//       desktop.instalarAplicacao(sc);
//       System.out.println(desktop.getAplicacoes().get(1).getNome());
//       System.out.println(desktop.getAplicacoes().get(1).getIsInstalled());


    }
}
