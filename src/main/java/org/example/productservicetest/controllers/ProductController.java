package org.example.productservicetest.controllers;
import org.example.productservicetest.dtos.ProductResponseDTo;
import org.example.productservicetest.exceptions.ProductNotFoundException;
import org.example.productservicetest.models.Product;
import org.example.productservicetest.services.ProductService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private ProductService productService;
    public ProductController(@Qualifier("fakestoreProductService") ProductService productService) {

        this.productService = productService;
    }
    @GetMapping("/{id}")
    public ProductResponseDTo getProduct(@PathVariable long id ) throws ProductNotFoundException, ProductNotFoundException {


        ResponseEntity responseEntity;
            Product product = productService.getProductById(id);
            ProductResponseDTo productResponseDTo = ProductResponseDTo.getProductDto(product);
//            responseEntity = new ResponseEntity(productResponseDTo, HttpStatus.OK);
//         //Here we are return model dto object to client but its a java object but
//        //when we call localhost:8080/products/1 in browser then it returns json file how it does
//        //it happens due to jackson who does the serialisation and deserialisation
//
//        return responseEntity;
        return productResponseDTo;

    }
    @GetMapping("/")
    public ResponseEntity<List<ProductResponseDTo>> getProducts() {
        List<ProductResponseDTo>  productResponseDTos= new ArrayList<>();
        List<Product> products = productService.getProducts();
        for(Product product : products) {
            ProductResponseDTo productResponseDTo = ProductResponseDTo.getProductDto(product);
            productResponseDTos.add(productResponseDTo);


        }
        return  ResponseEntity.ok(productResponseDTos);

    }



}
