package org.example.productcatalogservice_may2026.controllers;
import org.example.productcatalogservice_may2026.dtos.CategoryDto;
import org.example.productcatalogservice_may2026.dtos.ProductDto;
import org.example.productcatalogservice_may2026.models.Product;
import org.example.productcatalogservice_may2026.services.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//todo:Add put,patch,delete and read about restTemplate
//to manage life cycle of class by spring
//@Controller as it is rest api @and it will deal
// with either @json or @xml so it will better to handle by spring
// set as @Restcontroller
@RestController
public class ProductController {

    @Autowired
    //above annotation works as initialization during creation of this class object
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
    public ResponseEntity<ProductDto> getProductById(@PathVariable("ID")Long productId)
    {
//        ProductDto product =new ProductDto();
//        product.setId(ProductId);
//        return product;
        if(productId <=0L){
            return new ResponseEntity<>(null,HttpStatus.BAD_REQUEST);
        }

        Product product=productService.getProductById(productId);
        if(product!=null){
            ProductDto productDto= from(product);
            return new ResponseEntity<>(productDto, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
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



    private ProductDto from(Product product) {
        ProductDto productDto = new ProductDto();
        productDto.setName(product.getName());
        productDto.setId(product.getId());
        productDto.setDescription(product.getDescription());
        productDto.setPrice(product.getPrice());
        productDto.setImageUrl(product.getImageUrl());
        if(product.getCategory() != null) {
            CategoryDto categoryDto = new CategoryDto();
            categoryDto.setDescription(product.getCategory().getDescription());
            categoryDto.setName(product.getCategory().getName());
            categoryDto.setId(product.getCategory().getId());
            productDto.setCategory(categoryDto);
        }
        return productDto; }

}
