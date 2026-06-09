package com.truper.crudorders.service.impl;

import com.truper.crudorders.converter.OrderConverter;
import com.truper.crudorders.converter.ProductConverter;
import com.truper.crudorders.dto.OrderDTO;
import com.truper.crudorders.dto.ProductDTO;
import com.truper.crudorders.entity.OfficeEntity;
import com.truper.crudorders.entity.OrderEntity;
import com.truper.crudorders.entity.ProductEntity;
import com.truper.crudorders.exception.ResourceNotFoundException;
import com.truper.crudorders.repository.OfficeRepository;
import com.truper.crudorders.repository.OrderRepository;
import com.truper.crudorders.repository.ProductRepository;
import com.truper.crudorders.service.OrderService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service for orders actions
 */
@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final OfficeRepository officeRepository;

    public OrderServiceImpl(OrderRepository orderRepository, ProductRepository productRepository, OfficeRepository officeRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.officeRepository = officeRepository;
    }

    /**
     * Transactional method to save new order and products
     * @param orderDTO
     * @return new order
     */
    @Override
    @Transactional
    public OrderDTO create(OrderDTO orderDTO) throws ResourceNotFoundException {
        Optional<OfficeEntity> officeEntity = officeRepository.findById(orderDTO.getOffice().getId());
        if (officeEntity.isEmpty()) {
            throw new ResourceNotFoundException("Office not found");
        }
        //save order
        OrderEntity orderEntity = OrderConverter.toEntity(orderDTO, officeEntity.get());
        orderEntity = orderRepository.save(orderEntity);

        //save products
        List<ProductEntity> products = new ArrayList<>();
        OrderEntity finalOrderEntity = orderEntity;
        orderDTO.getProducts().forEach(product -> {
           ProductEntity productEntity = ProductConverter.toEntity(product, finalOrderEntity);
            products.add(productEntity);
        });
        productRepository.saveAll(products);
        return orderDTO;
    }

    /**
     * Get order by id
     * @param id
     * @return order
     */
    @Override
    public OrderDTO getById(Long id) throws ResourceNotFoundException {
        //validate order id
        Optional<OrderEntity> order = orderRepository.findById(id);
        if (order.isEmpty()) {
            throw new ResourceNotFoundException("Order not found");
        }
        //get products
        List<ProductEntity> products = productRepository.findByOrder(order.get());
        List<ProductDTO> productDTOS = ProductConverter.toDTOList(products);

        //converter to order dto
        return OrderConverter.toDTO(order.get(), productDTOS);
    }

    /**
     * Method to update products of order
     * @param orderDTO
     * @return updated order
     */
    @Override
    public OrderDTO update(OrderDTO orderDTO) throws ResourceNotFoundException {
        //validate order
        Optional<OrderEntity> optionalOrderEntity = orderRepository.findById(orderDTO.getId());
        if (optionalOrderEntity.isEmpty()) {
            throw new ResourceNotFoundException("Order not found");
        }
        //update entities
        List<ProductEntity> products = new ArrayList<>();
        orderDTO.getProducts().forEach(product -> {
            Optional<ProductEntity> optionalProductEntity = productRepository.findById(product.getId());
            if (optionalProductEntity.isPresent()) {
                ProductEntity entity = optionalProductEntity.get();
                entity.setPrice(product.getPrice());
                products.add(entity);
            }
        });
        //save changes
        productRepository.saveAll(products);

        return orderDTO;
    }
}
