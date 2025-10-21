package com.example.ProductManagement.service.impl;

import com.example.ProductManagement.dto.ProductDTO;
import com.example.ProductManagement.model.Product;
import com.example.ProductManagement.repository.ProductRepository;
import com.example.ProductManagement.service.ProductService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    public ProductServiceImpl(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    public Product addProduct(ProductDTO dto) {
        // Map DTO to Entity
        Product product = new Product(dto.getProductName().trim(), dto.getCategory().trim(), dto.getPrice(), dto.getQuantity());
        // Optionally check duplicates by name
        Optional<Product> existing = repo.findByProductNameIgnoreCase(dto.getProductName().trim());
        if (existing.isPresent()) {
            // update existing's fields or throw. We'll update quantity & price for this example:
            Product ex = existing.get();
            ex.setCategory(dto.getCategory().trim());
            ex.setPrice(dto.getPrice());
            ex.setQuantity(dto.getQuantity());
            return repo.save(ex);
        }
        return repo.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    @Override
    public List<Product> searchProducts(String name) {
        return repo.findByProductNameContainingIgnoreCase(name);
    }

    @Override
    public boolean deleteProductByName(String name) {
        Optional<Product> p = repo.findByProductNameIgnoreCase(name);
        if (p.isPresent()) {
            repo.delete(p.get());
            return true;
        }
        return false;
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return repo.findByCategoryIgnoreCase(category);
    }
}
