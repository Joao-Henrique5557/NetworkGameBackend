package com.joaohenrique.redes;

import com.joaohenrique.redes.model.devices.pc.PC;

import java.util.Scanner;

public class PCTests {
    static void main() {
        Scanner sc = new Scanner(System.in);

        PC pc1 = new PC();

        pc1.abrirAplicacao(sc);
    }
}
