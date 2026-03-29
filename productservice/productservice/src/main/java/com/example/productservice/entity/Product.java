package com.example.productservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Product Name
    @Column(nullable = false)
    private String name;

    // Category (Vegetables, Dairy, etc.)
    private String category;

    // Price
    @Column(nullable = false)
    private BigDecimal price;

    // Available Quantity (Stock)
    @Column(nullable = false)
    private int quantity;

    // Unit (kg, litre, packet)
    private String unit;

    // Availability status
    private boolean available;

    // Supplier / Vendor Name
    private String supplier;

    // Product Description
    private String description;
}