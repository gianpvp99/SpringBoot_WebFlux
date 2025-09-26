
package com.example.PracticandoSpringBoot.controller;

import com.example.PracticandoSpringBoot.application.UsuarioService;
import com.example.PracticandoSpringBoot.domain.Usuario;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final UsuarioService _usuarioService;
    
    public UsuarioController(UsuarioService usuarioService){
        this._usuarioService = usuarioService;
    }

    @GetMapping("/listar")
    public List<Usuario> listarUsuarios(){
        return _usuarioService.listarUsuarios();
    }
    
    @GetMapping("/obtener")
    public Usuario obtenerUsuario(@RequestBody Usuario usuario){
        return usuario;
    }
    
    @GetMapping("/listarAsync")
    public CompletableFuture<List<Usuario>> listarUsuariosAsync(){
        return _usuarioService.listarUsuariosAsync();
    }
}
