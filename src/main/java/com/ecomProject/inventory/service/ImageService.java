package com.ecomProject.inventory.service;

import com.ecomProject.inventory.model.ProductImage;
import com.ecomProject.inventory.repo.ImageRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class ImageService {
    @Autowired
    public ImageRepo imageRepo;

    public ProductImage uploadImage(MultipartFile image) throws IOException {
        ProductImage productImage = new ProductImage();
        productImage.setImageName(image.getOriginalFilename());
        productImage.setImage(image.getBytes());
        return productImage;
    }
}
