package org.example.productcatalogservice_may2026.services;

import org.example.productcatalogservice_may2026.models.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService implements IProductService{


    @Override
    public Product getProductById(Long Id) {
        return null;
    }

    @Override
    public List<Product> getAllProducts() {
        return List.of();
    }

    @Override
    public Product createProduct(Product product) {
        return null;
    }
}
