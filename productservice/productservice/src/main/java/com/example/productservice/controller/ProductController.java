package com.example.productservice.controller;

import com.example.productservice.entity.Product;
import com.example.productservice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@CrossOrigin // for frontend
public class ProductController {

    @Autowired
    private ProductService service;

    // ✅ Create
    @PostMapping
    public Product create(@RequestBody Product product) {
        return service.createProduct(product);
    }

    // ✅ Get All
    @GetMapping
    public List<Product> getAll() {
        return service.getAllProducts();
    }

    // ✅ Get By ID
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return service.getProductById(id);
    }

    // ✅ Update
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    // ✅ Delete
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.deleteProduct(id);
    }
}