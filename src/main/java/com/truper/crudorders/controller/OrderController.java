package com.truper.crudorders.controller;

import com.truper.crudorders.annotation.ExecutionTime;
import com.truper.crudorders.dto.OrderDTO;
import com.truper.crudorders.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller to order actions
 */
@RestController
@RequestMapping("/orders")
@Tag(name = "Orders controller", description = "Services for performing actions on purchase orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    /**
     * Path to create order
     * @param orderDTO object to create new order
     * @return new order
     */
    @ExecutionTime
    @PostMapping
    @Operation(summary = "Create order", description = "Create a new purchase order with your products")
    public ResponseEntity<OrderDTO> create(@RequestBody OrderDTO orderDTO) {
        orderDTO.setId(null);
        orderDTO.getProducts().forEach(product -> {
            product.setId(null);
        });
        OrderDTO order = orderService.create(orderDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    /**
     * Path to update order
     * @param orderDTO object to update
     * @return updated order
     */
    @ExecutionTime
    @PatchMapping
    @Operation(summary = "Update order", description = "Update product prices")
    public ResponseEntity<OrderDTO> update(@RequestBody OrderDTO orderDTO) {
        OrderDTO order = orderService.update(orderDTO);
        return ResponseEntity.ok(order);
    }

    /**
     * Get order by ID
     * @param id identifier order
     * @return order
     */
    @ExecutionTime
    @GetMapping("{id}")
    @Operation(summary = "Get order by id", description = "Returns a purchase order by id and its products")
    public ResponseEntity<OrderDTO> get(@PathVariable Long id) {
        OrderDTO order = orderService.getById(id);
        return ResponseEntity.ok(order);
    }
}
