package com.example.PracticandoSpringBoot.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter // genera getters para todos los campos
@NoArgsConstructor(access = AccessLevel.PROTECTED) //  necesario para JPA o frameworks que instancian por reflexión

/* @Setter //  abre el estado del objeto completamente, lo que rompe la encapsulación del dominio. */
/*@AllArgsConstructor // permite crear objetos sin validar las invariantes, lo cual va contra los principios de DDD. */

@Entity // Marca esta clase como una entidad JPA (se persiste en la BD)
@Table(name = "Usuarios")
public class Usuario {
    @Id  // Define la PK (obligatorio en toda entidad)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Estrategia de autoincremento
    private Long id;
    @Column(name = "Usuario", nullable = true)
    private String usuario;
    @Column(name = "Email", nullable = true)
    private String correo;

    public Usuario(Long id, String usuario, String correo) {
        if (usuario == null || usuario.isBlank()) throw new IllegalArgumentException("Usuario requerido");
        if (correo == null || correo.isBlank()) throw new IllegalArgumentException("Correo requerido");
        this.id = id;
        this.usuario = usuario;
        this.correo = correo;
    }
    
    public void changeEmail(String correo) {
        if (correo == null || correo.isBlank()) throw new IllegalArgumentException("Correo inválido");
        this.correo = correo;
    }

    public void changeUser (String usuario) {
        if (usuario == null || usuario.isBlank()) throw new IllegalArgumentException("Usuario inválido");
        this.usuario = usuario;
    }
}
