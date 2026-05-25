package com.ex.bai3.controller;

import com.ex.bai3.model.dto.InventoryRequest;
import com.ex.bai3.model.dto.ProductRequest;
import com.ex.bai3.model.entity.Product;
import com.ex.bai3.model.entity.WarehouseKeeper;
import com.ex.bai3.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/products")
    public Product createProduct(
            @Valid @RequestBody ProductRequest request
    ) {
        return inventoryService.createProduct(request);
    }

    @PostMapping("/keepers")
    public WarehouseKeeper createKeeper(
            @RequestBody WarehouseKeeper keeper
    ) {
        return inventoryService.createKeeper(keeper);
    }

    @PostMapping("/inventory/import")
    public String importStock(
            @Valid @RequestBody InventoryRequest request
    ) {
        return inventoryService.importStock(request);
    }

    @PostMapping("/inventory/export")
    public String exportStock(
            @Valid @RequestBody InventoryRequest request
    ) {
        return inventoryService.exportStock(request);
    }

    @GetMapping("/inventory/low-stock")
    public List<Product> lowStockProducts() {
        return inventoryService.lowStockProducts();
    }
}
