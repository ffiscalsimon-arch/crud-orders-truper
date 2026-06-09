package com.truper.crudorders.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Product entity
 */
@Entity
@Table(name = "productos")
@Getter
@Setter
@NoArgsConstructor
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="producto_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="orden_id")
    private OrderEntity order;

    @Column(name="codigo", nullable = false, length = 20)
    private String code;

    @Column(name="descripcion", nullable = false, length = 200)
    private String description;

    @Column(name = "precio", nullable = false)
    private BigDecimal price;
}
