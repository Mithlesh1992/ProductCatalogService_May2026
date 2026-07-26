package org.example.productcatalogservice_may2026.services;

import org.example.productcatalogservice_may2026.models.Product;

import java.util.List;

public interface IProductService {
    Product getProductById(Long Id);
    List<Product> getAllProducts();
    Product createProduct(Product product);

}
