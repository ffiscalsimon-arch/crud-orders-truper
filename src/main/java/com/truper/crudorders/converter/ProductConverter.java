package com.truper.crudorders.converter;

import com.truper.crudorders.dto.ProductDTO;
import com.truper.crudorders.entity.OrderEntity;
import com.truper.crudorders.entity.ProductEntity;

import java.util.ArrayList;
import java.util.List;

public class ProductConverter {

    public static ProductEntity toEntity(ProductDTO dto, OrderEntity orderEntity) {
        ProductEntity product = new ProductEntity();
        product.setId(dto.getId());
        product.setOrder(orderEntity);
        product.setCode(dto.getCode());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        return product;
    }

    public static ProductDTO toDTO(ProductEntity dto) {
        ProductDTO product = new ProductDTO();
        product.setId(dto.getId());
        product.setCode(dto.getCode());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        return product;
    }

    public static List<ProductDTO> toDTOList(List<ProductEntity> products) {
        List<ProductDTO> dtos = new ArrayList<>();
        products.forEach(product -> dtos.add(toDTO(product)));
        return dtos;
    }
}
