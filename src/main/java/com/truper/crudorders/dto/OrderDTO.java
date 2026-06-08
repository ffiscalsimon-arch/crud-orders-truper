package com.truper.crudorders.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Order DTO
 * Object to save an order
 */
@Getter
@Setter
@NoArgsConstructor
public class OrderDTO {
    private Long id;
    private OfficeDTO office;
    private BigDecimal total;
    private List<ProductDTO> products;
    private LocalDateTime date;
}
