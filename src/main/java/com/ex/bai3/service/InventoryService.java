package com.ex.bai3.service;

import com.ex.bai3.model.dto.InventoryRequest;
import com.ex.bai3.model.dto.ProductRequest;
import com.ex.bai3.model.entity.Product;
import com.ex.bai3.model.entity.WarehouseKeeper;
import com.ex.bai3.repository.ProductRepository;
import com.ex.bai3.repository.WarehouseKeeperRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {

    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository keeperRepository;

    public Product createProduct(ProductRequest request) {

        Product product = Product.builder()
                .name(request.getName())
                .quantity(request.getQuantity())
                .sku(request.getSku())
                .build();

        log.info("Tạo sản phẩm thành công với SKU {}", request.getSku());

        return productRepository.save(product);
    }

    public WarehouseKeeper createKeeper(WarehouseKeeper keeper) {

        log.info("Tạo thủ kho {}", keeper.getFullName());

        return keeperRepository.save(keeper);
    }

    @Transactional
    public String importStock(InventoryRequest request) {

        WarehouseKeeper keeper = keeperRepository.findById(request.getKeeperId())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy thủ kho {}", request.getKeeperId());
                    return new RuntimeException("Không tìm thấy thủ kho");
                });

        Product product = productRepository.findBySku(request.getSku())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy SKU {}", request.getSku());
                    return new RuntimeException("Không tìm thấy SKU");
                });

        productRepository.importStock(
                request.getSku(),
                request.getQuantity()
        );

        log.info("Keeper {} nhập {} sản phẩm cho SKU {}",
                keeper.getFullName(),
                request.getQuantity(),
                request.getSku());

        return "Nhập kho thành công";
    }

    @Transactional
    public String exportStock(InventoryRequest request) {

        try {

            WarehouseKeeper keeper = keeperRepository.findById(request.getKeeperId())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy thủ kho {}", request.getKeeperId());
                        return new RuntimeException("Không tìm thấy thủ kho");
                    });

            Product product = productRepository.findBySku(request.getSku())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy SKU {}", request.getSku());
                        return new RuntimeException("Không tìm thấy SKU");
                    });

            if (product.getQuantity() < request.getQuantity()) {

                log.warn("Xuất kho vượt tồn kho cho SKU {}", request.getSku());

                throw new IllegalArgumentException(
                        "Số lượng xuất hàng vượt quá tồn kho hiện tại!"
                );
            }

            productRepository.exportStock(
                    request.getSku(),
                    request.getQuantity()
            );

            log.info("Keeper {} xuất {} sản phẩm cho SKU {}",
                    keeper.getFullName(),
                    request.getQuantity(),
                    request.getSku());

            return "Xuất kho thành công";

        } catch (DataAccessException e) {

            log.error("Lỗi DB khi xuất kho", e);

            throw e;
        }
    }

    public List<Product> lowStockProducts() {

        return productRepository.findByQuantityLessThan(5L);
    }
}