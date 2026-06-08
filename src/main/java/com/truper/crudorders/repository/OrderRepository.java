package com.truper.crudorders.repository;

import com.truper.crudorders.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Order repository
 */
public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
}
