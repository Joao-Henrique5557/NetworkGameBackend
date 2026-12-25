package com.joaohenrique.redes.controller;

import com.joaohenrique.redes.model.User;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.joaohenrique.redes.model.devices.host.Host;

@RestController
@RequestMapping("/api/pc")
public class PcController {
    @PostMapping("/cadastrar_pc")
    public void cadastrarPc(Host host, User user){

    }
}
