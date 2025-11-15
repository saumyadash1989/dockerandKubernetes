package org.example.productservicetest.dtos;


import lombok.Getter;
import lombok.Setter;
import org.example.productservicetest.models.Category;
import org.example.productservicetest.models.Product;

@Getter
@Setter
public class FakeStoreProductDto {
    private long id;
    private String title;
    private String description;
    private double price;
    private String category;
    private String image;

    public org.example.productservicetest.models.Product toProduct() {
        Product product = new Product();
        product.setId(this.id);
        Category category = new Category();
        category.setName(this.getCategory());
        product.setCategory(category);
        product.setPrice(this.getPrice());
        product.setDescrption(this.getDescription());
        product.setImage(this.getImage());
        product.setTitle(this.getTitle());
        return product;

    }

}
