package com.example.ProductManagement.service;

import com.example.ProductManagement.dto.ProductDTO;
import com.example.ProductManagement.model.Product;

import java.util.List;

public interface ProductService {
    Product addProduct(ProductDTO dto);
    List<Product> getAllProducts();
    List<Product> searchProducts(String name);
    boolean deleteProductByName(String name);
    List<Product> getProductsByCategory(String category);
}
