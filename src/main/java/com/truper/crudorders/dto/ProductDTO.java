package com.truper.crudorders.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class ProductDTO {
    private Long id;
    private String code;
    private String description;
    private BigDecimal price;
}
