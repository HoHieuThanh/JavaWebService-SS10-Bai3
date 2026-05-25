package com.ex.bai3.repository;

import com.ex.bai3.model.entity.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    List<Product> findByQuantityLessThan(Long quantity);

    @Modifying
    @Query("""
            update Product p
            set p.quantity = p.quantity - :qty
            where p.sku = :sku
            """)
    int exportStock(@Param("sku") String sku,
                    @Param("qty") Long qty);

    @Modifying
    @Query("""
            update Product p
            set p.quantity = p.quantity + :qty
            where p.sku = :sku
            """)
    int importStock(@Param("sku") String sku,
                    @Param("qty") Long qty);
}
