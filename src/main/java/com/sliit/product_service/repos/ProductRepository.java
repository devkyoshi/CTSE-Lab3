package com.sliit.product_service.repos;

import com.sliit.product_service.modals.Product;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository for CRUD operations on products.
 */
public interface ProductRepository extends JpaRepository<Product, Long> {
}
