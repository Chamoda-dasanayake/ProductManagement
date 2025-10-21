package com.example.ProductManagement.controller;

import com.example.ProductManagement.dto.ProductDTO;
import com.example.ProductManagement.model.Product;
import com.example.ProductManagement.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class productController {

    private final ProductService service;
    public productController(ProductService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<?> addProduct(@Valid @RequestBody ProductDTO dto) {
        Product saved = service.addProduct(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAll() {
        return ResponseEntity.ok(service.getAllProducts());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(service.getProductsByCategory(category));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Product>> search(@RequestParam("q") String q) {
        return ResponseEntity.ok(service.searchProducts(q));
    }

    @DeleteMapping("/{name}")
    public ResponseEntity<?> deleteByName(@PathVariable String name) {
        boolean removed = service.deleteProductByName(name);
        if (removed) {
            return ResponseEntity.ok().body("Product deleted");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
        }
    }
}
