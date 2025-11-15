package org.example.productservicetest.models;


import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter

public class Product extends BaseModel implements Serializable {
    private String descrption;
    private double price;

      private Category category;
      private String title;
      private String image;



}
