package com.truper.crudorders.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usuario_id")
    private Long id;

    @Column(name = "usuario", unique = true, nullable = false,  length = 50)
    private String username;

    @Column(name = "contrasenia", nullable = false)
    private String password;

    @Column(name = "rol", nullable = false, length = 50)
    private String role;

    @Column(name = "fecha")
    @CreationTimestamp
    private LocalDateTime creationDate;
}
