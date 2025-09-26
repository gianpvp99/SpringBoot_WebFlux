
package com.example.PracticandoSpringBoot.application;

import com.example.PracticandoSpringBoot.domain.Usuario;
import com.example.PracticandoSpringBoot.infrastructure.repository.UsuarioRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final List<Usuario> usuarios = new ArrayList<>();
    private final UsuarioRepository _usuarioRepository;
    public UsuarioService(UsuarioRepository usuarioRepository){
        this._usuarioRepository = usuarioRepository;
        usuarios.add(new Usuario(1L,"Gianpiervp","gianpvp99@gmail.com"));
        usuarios.add(new Usuario(2L,"RicardoSP","ricardosp@gmail.com"));
        usuarios.add(new Usuario(3L,"Franciscotm","franciscotm@gmail.com"));
    }
    
    public List<Usuario> listarUsuarios(){
        var repository = _usuarioRepository.listarUsuarios();
        /*usuarios.add(new Usuario(1L,"Gianpiervp","gianpvp99@gmail.com"));
        usuarios.add(new Usuario(1L,"RicardoSP","ricardosp@gmail.com"));
        usuarios.add(new Usuario(1L,"Franciscotm","franciscotm@gmail.com"));
        */
        return repository;
    }
    
    public CompletableFuture<List<Usuario>> listarUsuariosAsync() {
        var repository = _usuarioRepository.listarUsuariosAsync();
        return repository;
    }
}
