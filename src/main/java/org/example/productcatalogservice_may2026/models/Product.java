package org.example.productcatalogservice_may2026.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Product extends BaseModel{
  private String description;
  private String imageUrl;
  private Double price;
  private Category category;
  private Double primeSaleDiscount;
}
