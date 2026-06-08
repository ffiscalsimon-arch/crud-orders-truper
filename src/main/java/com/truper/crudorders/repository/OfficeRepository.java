package com.truper.crudorders.repository;

import com.truper.crudorders.entity.OfficeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Office repository
 * Access to data offices
 */
public interface OfficeRepository extends JpaRepository<OfficeEntity, Long> {
}
