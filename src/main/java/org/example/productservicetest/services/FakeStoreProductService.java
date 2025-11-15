package org.example.productservicetest.services;


import org.example.productservicetest.dtos.FakeStoreProductDto;
import org.example.productservicetest.exceptions.ProductNotFoundException;
import org.example.productservicetest.models.Product;
import org.springframework.beans.factory.annotation.Qualifier;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service("fakestoreProductService")
public class FakeStoreProductService implements ProductService {
  private final String url="https://fakestoreapi.com/products/";
    RestTemplate restTemplate;

    public FakeStoreProductService(@Qualifier("getRestTemplate" ) RestTemplate restTemplate) {
        this.restTemplate = restTemplate;


    }

    @Override
    public List<Product> getProducts() {

      FakeStoreProductDto[] list= restTemplate.getForObject(url, FakeStoreProductDto[].class);
      List<Product>  products=new ArrayList<>();
      for(FakeStoreProductDto fakeStoreProductDto:list){
         products.add( fakeStoreProductDto.toProduct());


      }
      return products;

    }

    @Override
    public Product getProductById(long id) throws ProductNotFoundException {
        Product p= restTemplate.getForObject(url+id, FakeStoreProductDto.class).toProduct();
         return p;
    }


}
