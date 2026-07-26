package org.example.productcatalogservice_may2026.models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public abstract class BaseModel {
 private Long id;
 private String name;
 private Date createdAt;
 private Date LastUpdatedAt;
 private State state;
}
