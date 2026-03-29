package com.example.productservice.feigin;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "inventory-service")
public interface InventoryClient {

    @GetMapping("/inventory/check")
    boolean checkStock(@RequestParam Long productId,
                       @RequestParam int qty);

    @PostMapping("/inventory/reduce")
    String reduceStock(@RequestParam Long productId,
                       @RequestParam int qty);
}