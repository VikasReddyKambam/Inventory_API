package com.ecomProject.inventory.repo;

import com.ecomProject.inventory.model.ProductData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<ProductData, Integer> {
}
