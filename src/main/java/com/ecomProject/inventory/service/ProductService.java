package com.ecomProject.inventory.service;

import com.ecomProject.inventory.model.MessageResponseDTO;
import com.ecomProject.inventory.model.ProductData;
import com.ecomProject.inventory.model.ProductResponseDTO;
import com.ecomProject.inventory.repo.ImageRepo;
import com.ecomProject.inventory.repo.ProductRepo;
import org.aspectj.bridge.IMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    public ProductRepo productRepo;
    @Autowired
    public ImageRepo imageRepo;
    @Autowired
    public ImageService imageService;

    public MessageResponseDTO addProduct(String productName, String taxable, String stock, String price, MultipartFile image) throws IOException {
        ProductData productData = new ProductData();
        productData.setProductName(productName);
        productData.setStock(Integer.parseInt(stock));
        productData.setTaxable(Boolean.parseBoolean(taxable));
        productData.setPrice(Double.parseDouble(price));
        productData.setProductImage(imageService.uploadImage(image));
        productRepo.save(productData);
        MessageResponseDTO dto = new MessageResponseDTO();
        dto.setMessage("Product added successfully");
        return dto;
    }

    public List<ProductResponseDTO> getProducts() {
        List<ProductData> products = productRepo.findAll();
        List<ProductResponseDTO> dtos = new ArrayList<>();
        for(ProductData product : products){
            ProductResponseDTO dto = new ProductResponseDTO();
            dto.setId(product.getProductId());
            dto.setName(product.getProductName());
            dto.setStock(product.getStock());
            dto.setPrice(product.getPrice());
            dto.setTaxable(product.getTaxable());
            dto.setBase64Image(Base64.getEncoder().encodeToString(product.getProductImage().getImage()));
            dtos.add(dto);
        }
        return dtos;
    }

    public MessageResponseDTO deleteProduct(int id) {
        productRepo.deleteById(id);
        MessageResponseDTO dto = new MessageResponseDTO();
        dto.setMessage("Deleted successfully.");
        return dto;
    }

    public MessageResponseDTO updateProduct(int id, String name, double price, double stock, String taxable, MultipartFile image) {
        productRepo.findById(id).map(productData -> {
            productData.setPrice(price);
            productData.setProductName(name);
            productData.setStock(stock);
            productData.setTaxable(Boolean.parseBoolean(taxable));
            try {
                if(image != null) {
                    productData.setProductImage(imageService.uploadImage(image));
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return productRepo.save(productData);
        });

        MessageResponseDTO dto = new MessageResponseDTO();
        dto.setMessage("Updated Successfully");
        return dto;
    }
}

