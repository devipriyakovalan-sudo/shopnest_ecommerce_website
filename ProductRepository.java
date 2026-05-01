// ── ProductRepository.java ──────────────────────────────────────────────────
package com.shopnest.repository;

import com.shopnest.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryAndActiveTrue(String category);

    List<Product> findByActiveTrue();

    List<Product> findByNameContainingIgnoreCaseAndActiveTrue(String name);

    @Query("SELECT p FROM Product p WHERE p.badge = 'SALE' AND p.active = true")
    List<Product> findSaleProducts();

    @Query("SELECT p FROM Product p WHERE p.isNew = true AND p.active = true")
    List<Product> findNewArrivals();

    @Query("SELECT p FROM Product p WHERE p.active = true ORDER BY p.rating DESC")
    List<Product> findTopRated();
}
