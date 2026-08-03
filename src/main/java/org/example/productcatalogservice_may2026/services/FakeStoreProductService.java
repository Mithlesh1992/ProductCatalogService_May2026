package org.example.productcatalogservice_may2026.services;

import org.example.productcatalogservice_may2026.dtos.FakeStoreProductDto;
import org.example.productcatalogservice_may2026.models.Category;
import org.example.productcatalogservice_may2026.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;



import java.util.List;

@Service
//service annotation means don't
// need to have more objects of this class and
// also it will maintained by spring only.
// that's why provided annotation as @service
public class FakeStoreProductService implements IProductService{
    // @Autowired
     private RestTemplate restTemplate;

     @Autowired
     private RestTemplateBuilder restTemplateBuilder;

    @Override
    public Product getProductById(Long Id) {
        restTemplate=restTemplateBuilder.build();
       // FakeStoreProductDto fakestoreProductDto=restTemplate.getForObject("https://fakestoreapi.com/products/{id}", FakeStoreProductDto.class,Id);
        //toget status code
        ResponseEntity<FakeStoreProductDto> fakeStoreProductDtoResponseEntity=
                restTemplate.getForEntity("https://fakestoreapi.com/products/"+Id,FakeStoreProductDto.class,Id);

        if(fakeStoreProductDtoResponseEntity.hasBody() &&
                fakeStoreProductDtoResponseEntity.getStatusCode()
                        .equals(HttpStatusCode.valueOf(200))){
            return from(fakeStoreProductDtoResponseEntity.getBody());
        }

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


    private Product from(FakeStoreProductDto fakeStoreProductDto) {
        Product product = new Product();
        product.setId(fakeStoreProductDto.getId());
        product.setName(fakeStoreProductDto.getTitle());
        product.setDescription(fakeStoreProductDto.getDescription());
        product.setPrice(fakeStoreProductDto.getPrice());
        product.setImageUrl(fakeStoreProductDto.getImage());
        Category category = new Category();
        category.setName(fakeStoreProductDto.getCategory());
        product.setCategory(category);
        return product;
    }

}
