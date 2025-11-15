package org.example.productservicetest.services;


import org.example.productservicetest.exceptions.ProductNotFoundException;
import org.example.productservicetest.models.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {
    public List<Product> getProducts();

    public Product getProductById(long  id) throws ProductNotFoundException;

}
