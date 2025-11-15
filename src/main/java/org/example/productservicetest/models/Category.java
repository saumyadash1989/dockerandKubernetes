package org.example.productservicetest.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;


import java.io.Serializable;
import java.util.List;
@Getter
@Setter

public class Category extends BaseModel implements Serializable {
    private String name;
    @JsonIgnore
    private List<Product> products;

}
