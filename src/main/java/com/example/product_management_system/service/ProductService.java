package com.example.product_management_system.service;

import com.example.product_management_system.model.ProductModel;
import com.example.product_management_system.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {

        this.repository = repository;
    }

    // Create Products
    public ProductModel addProduct(ProductModel product){

        return repository.save(product);
    }

    //Display Products
    public List<ProductModel> getProducts(){
        return repository.findAll();
    }

    //Update Products
    public ProductModel updateProduct(String id, ProductModel product){
        ProductModel existingProduct = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No Product found"));
        existingProduct.setName(product.getName());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setCategory(product.getCategory());

        return repository.save(existingProduct);
    }

    //Delete Products
    public void deleteProduct(String id){
        repository.deleteById(id);
    }
}
