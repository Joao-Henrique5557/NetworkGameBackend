package com.joaohenrique.redes.controller;

import org.apache.catalina.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @PostMapping("/cadastrar_usuario")
    public void cadastrarUsuario(User user){

    }

    @GetMapping("/lista_usuarios")
    public List<User> listaUsuarios(){
        return null;
    }
}
