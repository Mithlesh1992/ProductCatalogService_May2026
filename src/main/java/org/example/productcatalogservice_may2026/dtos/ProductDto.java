package org.example.productcatalogservice_may2026.dtos;

import lombok.Getter;
import lombok.Setter;
import org.example.productcatalogservice_may2026.models.Category;
@Setter
@Getter
public class ProductDto {
    private Long Id;
    private String name;
    private String description;
    private String imageUrl;
    private Double price;
    private categoryDto category;
}
