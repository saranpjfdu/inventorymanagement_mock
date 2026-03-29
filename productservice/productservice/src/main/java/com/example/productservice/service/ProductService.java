package com.example.productservice.service;

import com.example.productservice.entity.Product;

import com.example.productservice.feigin.InventoryClient;
import com.example.productservice.repo.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    @Autowired
    private InventoryClient inventoryClient;

    // ✅ Create Product
    public Product createProduct(Product product) {
        return repo.save(product);
    }

    // ✅ Get All Products
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    // ✅ Get Product by ID
    public Product getProductById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // ✅ Update Product
    public Product updateProduct(Long id, Product updatedProduct) {
        Product product = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setName(updatedProduct.getName());
        product.setCategory(updatedProduct.getCategory());
        product.setPrice(updatedProduct.getPrice());
        product.setQuantity(updatedProduct.getQuantity());
        product.setUnit(updatedProduct.getUnit());
        product.setAvailable(updatedProduct.isAvailable());
        product.setSupplier(updatedProduct.getSupplier());
        product.setDescription(updatedProduct.getDescription());

        return repo.save(product);
    }

    // ✅ Delete Product
    public String deleteProduct(Long id) {
        repo.deleteById(id);
        return "Product deleted successfully";
    }

    // 🔥 NEW: Order Product (Microservice Communication)
    public String orderProduct(Long productId, int qty) {

        // 1️⃣ Check inventory
        boolean available = inventoryClient.checkStock(productId, qty);

        if (!available) {
            return "Out of Stock ❌";
        }

        // 2️⃣ Reduce stock
        inventoryClient.reduceStock(productId, qty);

        return "Order Placed Successfully ✅";
    }
}