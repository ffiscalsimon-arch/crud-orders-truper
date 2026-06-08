package com.truper.crudorders.converter;

import com.truper.crudorders.dto.OfficeDTO;
import com.truper.crudorders.dto.OrderDTO;
import com.truper.crudorders.dto.ProductDTO;
import com.truper.crudorders.entity.OfficeEntity;
import com.truper.crudorders.entity.OrderEntity;

import java.util.List;

public class OrderConverter {

    public static OrderDTO toDTO(OrderEntity order, List<ProductDTO> productDTOS) {
        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        OfficeDTO officeDTO = OfficeConverter.toDTO(order.getOffice());
        dto.setOffice(officeDTO);
        dto.setDate(order.getDateTime());
        dto.setTotal(order.getTotal());
        dto.setProducts(productDTOS);
        return dto;
    }

    public static OrderEntity toEntity(OrderDTO dto, OfficeEntity office) {
        OrderEntity entity = new OrderEntity();
        entity.setId(dto.getId());
        entity.setOffice(office);
        entity.setDateTime(dto.getDate());
        entity.setTotal(dto.getTotal());
        return entity;
    }
}
