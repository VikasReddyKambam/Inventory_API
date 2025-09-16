package com.ecomProject.inventory.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponseDTO {
        private int id;
        private String name;
        private double price;
        private Boolean taxable;
        private double stock;
        private String base64Image;
}
