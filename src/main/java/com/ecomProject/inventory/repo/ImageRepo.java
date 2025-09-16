package com.ecomProject.inventory.repo;

import com.ecomProject.inventory.model.ProductImage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImageRepo extends JpaRepository<ProductImage, Integer> {
}
