package com.truper.crudorders.service;

import com.truper.crudorders.dto.OrderDTO;

public interface OrderService {
    OrderDTO create(OrderDTO orderDTO);
    OrderDTO getById(Long id);
    OrderDTO update(OrderDTO orderDTO);
}
