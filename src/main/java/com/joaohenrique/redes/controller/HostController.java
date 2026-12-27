package com.joaohenrique.redes.controller;

import com.joaohenrique.redes.model.User;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.joaohenrique.redes.model.devices.host.Host;

@RestController
@RequestMapping("/api/host")
public class HostController {
    @PostMapping("/cadastrar_host")
    public void cadastrarHost(Host host, User user){

    }
}
