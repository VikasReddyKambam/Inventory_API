package com.ecomProject.inventory.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int productId;
    public String productName;
    public double stock;
    public boolean taxable;
    public double price;
    @OneToOne(cascade = CascadeType.ALL)
    public ProductImage productImage;

    public Boolean getTaxable() {
        return this.taxable;
    }
}
