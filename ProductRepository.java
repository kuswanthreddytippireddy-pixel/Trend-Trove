package com.trendtrove.repository;

import com.trendtrove.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Find all products in a category (e.g. "kids", "men", "women")
    List<Product> findByCategory(String category);

    // Find new arrivals
    List<Product> findByNewArrivalTrue();
}
