package com.truper.crudorders.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Office entity
 */
@Entity
@Table(name = "sucursales")
@Getter
@Setter
@NoArgsConstructor
public class OfficeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sucursal_id")
    private Long id;

    @Column(name = "nombre", nullable = false, length = 50)
    private String name;
}
