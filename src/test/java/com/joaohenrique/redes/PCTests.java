package com.joaohenrique.redes;

import com.joaohenrique.redes.model.devices.host.Host;

import java.util.Scanner;

public class PCTests {
    static void main() {
        Scanner sc = new Scanner(System.in);

        Host host1 = new Host();

        host1.abrirAplicacao(sc);
    }
}
