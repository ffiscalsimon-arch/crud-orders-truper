package com.truper.crudorders.controller;

import com.truper.crudorders.dto.OrderDTO;
import com.truper.crudorders.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller to order actions
 */
@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    /**
     * Path to create order
     * @param orderDTO
     * @return new order
     */
    @PostMapping
    public ResponseEntity<OrderDTO> create(@RequestBody OrderDTO orderDTO) {
        OrderDTO order = orderService.create(orderDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    /**
     * Path to update order
     * @param orderDTO
     * @return updated order
     */
    @PatchMapping
    public ResponseEntity<OrderDTO> update(@RequestBody OrderDTO orderDTO) {
        OrderDTO order = orderService.update(orderDTO);
        return ResponseEntity.ok(order);
    }

    /**
     * Get order by ID
     * @param id
     * @return order
     */
    @GetMapping("{id}")
    public ResponseEntity<OrderDTO> get(@PathVariable Long id) {
        OrderDTO order = orderService.getById(id);
        return ResponseEntity.ok(order);
    }
}
