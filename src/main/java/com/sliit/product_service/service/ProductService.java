package com.sliit.product_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.sliit.product_service.modals.Product;
import com.sliit.product_service.repos.ProductRepository;

/**
 * Service layer for product operations.
 */
@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Creates a new product.
     *
     * @param product product to save
     * @return saved product
     */
    public Product createProduct(Product product) {
        if (product.getId() != null && product.getId() <= 0) {
            product.setId(null);
        }
        return productRepository.save(product);
    }

    /**
     * Returns all products.
     *
     * @return list of products
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Finds a product by id.
     *
     * @param id product id
     * @return optional product
     */
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    /**
     * Deletes a product by id.
     *
     * @param id product id
     * @return true if deleted, false if not found
     */
    public boolean deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            return false;
        }
        productRepository.deleteById(id);
        return true;
    }
}
