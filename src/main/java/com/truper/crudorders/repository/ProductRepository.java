package com.truper.crudorders.repository;

import com.truper.crudorders.entity.OfficeEntity;
import com.truper.crudorders.entity.OrderEntity;
import com.truper.crudorders.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Product repository
 */
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    List<ProductEntity> findByOrder(OrderEntity orderEntity);
}
