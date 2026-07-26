package org.example.productcatalogservice_may2026.controllers;
import org.example.productcatalogservice_may2026.dtos.ProductDto;
import org.example.productcatalogservice_may2026.models.Category;
import org.example.productcatalogservice_may2026.models.Product;
import org.example.productcatalogservice_may2026.services.IProductService;
import org.example.productcatalogservice_may2026.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

//todo:Add put,patch,delete and read about restTemplate
//to manage life cycle of class by spring
//@Controller as it is rest api @and it will deal
// with either @json or @xml so it will better to handle by spring
// set as @Restcontroller
@RestController
public class ProductController {

    @Autowired
    private IProductService productService;

    @GetMapping("/products")
    public List<ProductDto> getAllProducts()
    {
//        List<ProductDto> products=new ArrayList<>();
//        ProductDto product=new ProductDto();
//        product.setName("iPhone");
//        products.add(product);
//        return products;
        return null;
    }

    @GetMapping("/products/{ID}")
    public ProductDto getProductById(@PathVariable("ID")Long ProductId)
    {
//        ProductDto product =new ProductDto();
//        product.setId(ProductId);
//        return product;

        return null;
    }
//    @GetMapping("/products/{catId}/{prodId}")
//    public Product getProductById(@PathVariable("catId") Long categoryId,@PathVariable("prodId")Long ProductId){
//        Product product =new Product();
//        Category category=new Category();
//        category.setId(categoryId);
//        product.setCategory(category);
//        product.setId(ProductId);
//        return product;
//    }
    @PostMapping("/products")
    public ProductDto createProduct(@RequestBody ProductDto input)
    {
        return input;
    }

}
