package com.example.PracticandoSpringBoot.infrastructure.repository;

import com.example.PracticandoSpringBoot.domain.repository.IUsuarioRepository;
import com.example.PracticandoSpringBoot.domain.Usuario;
import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Repository;

@Repository
public class UsuarioRepository implements IUsuarioRepository{

    private final JpaUsuarioRepository _jpaUsuarioRepo;
    private final Executor _dbExecutor;
    
    public UsuarioRepository(JpaUsuarioRepository jpaUsuarioRepo, Executor dbExecutor){
        this._jpaUsuarioRepo = jpaUsuarioRepo;
        this._dbExecutor = dbExecutor;
    }
    
    
    @Override
    public List<Usuario> listarUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
            usuarios.add(new Usuario(1L,"Gianpiervp","gianpvp99@gmail.com"));
            usuarios.add(new Usuario(2L,"RicardoSP","ricardosp@gmail.com"));
            usuarios.add(new Usuario(3L,"Franciscotm","franciscotm@gmail.com"));
        var response = _jpaUsuarioRepo.findAll();
        return response;
    }
    
    @Override
    @Async("dbExecutor")
    @Transactional
    public CompletableFuture<List<Usuario>> listarUsuariosAsync(){
        return CompletableFuture.supplyAsync(_jpaUsuarioRepo::findAll, _dbExecutor);
    }
    
}
