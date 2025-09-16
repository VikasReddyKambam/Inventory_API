package com.ecomProject.inventory.controller;

import com.ecomProject.inventory.model.MessageResponseDTO;
import com.ecomProject.inventory.model.ProductData;
import com.ecomProject.inventory.model.ProductResponseDTO;
import com.ecomProject.inventory.service.ImageService;
import com.ecomProject.inventory.service.ProductService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Base64;
import java.util.List;


@RestController
@RequestMapping("/inventory")
@CrossOrigin(origins = "http://localhost:3000")
public class ProductController {
    @Autowired
    ProductService productService;
    @Autowired
    ImageService imageService;
    @PostMapping("/addProduct")
    @CrossOrigin(origins = "http://localhost:3000")
    public ResponseEntity<MessageResponseDTO> addProduct(@RequestParam("image") MultipartFile image,
                                             @RequestParam("name") String productName,
                                             @RequestParam("taxable") String taxable,
                                             @RequestParam("stock") String stock,
                                             @RequestParam("price") String price) throws IOException {

        MessageResponseDTO dto = productService.addProduct(productName, taxable, stock, price, image);

        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

    @GetMapping("/products")
    public ResponseEntity<List<ProductResponseDTO>> getProducts(){
        List<ProductResponseDTO> products = productService.getProducts();
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @DeleteMapping("/deleteProduct/{id}")
    public ResponseEntity<MessageResponseDTO> deleteProducts(@PathVariable("id") String id){
        int ID = Integer.parseInt(id);
        MessageResponseDTO dto = productService.deleteProduct(ID);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }


    @PutMapping("/updateItem")
    public ResponseEntity<MessageResponseDTO> updateProduct(@RequestParam("id") int id,
                                                            @RequestParam("name") String name,
                                                            @RequestParam("price") double price,
                                                            @RequestParam("stock") double stock,
                                                            @RequestParam("taxable") String taxable,
                                                            @RequestParam(name = "image", required = false) MultipartFile image
                                                            ){
        MessageResponseDTO dto = productService.updateProduct(id, name, price, stock, taxable, image);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }
}
