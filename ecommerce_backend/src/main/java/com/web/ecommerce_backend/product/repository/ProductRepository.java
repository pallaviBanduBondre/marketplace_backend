package com.web.ecommerce_backend.product.repository;

import com.web.ecommerce_backend.product.entity.ProductEntity;
import com.web.ecommerce_backend.product.enums.ProductStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    List<ProductEntity> findByStatus (ProductStatus status);
    Page<ProductEntity> findByStatus (ProductStatus status, Pageable pageable);
}
