package com.example.PracticandoSpringBoot.domain.repository;

import com.example.PracticandoSpringBoot.domain.Usuario;
import java.util.List;
import java.util.concurrent.CompletableFuture;


public interface IUsuarioRepository {
    
    List<Usuario> listarUsuarios();
    CompletableFuture<List<Usuario>> listarUsuariosAsync();
}
