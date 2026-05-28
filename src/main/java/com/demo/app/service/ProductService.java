package com.demo.app.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.demo.app.model.Product;

@Service
public class ProductService {

    List<Product> products = new ArrayList<>(Arrays.asList(new Product(101, "Laptop", 10000),
            new Product(102, "Mobile", 20000),
            new Product(103, "Smart Watch", 3000)));

    public List<Product> getProduct() {
        return products;
    }

    public Product getProductById(int productId) {
        return products.stream().filter(p -> p.getProductId() == productId).findFirst().get();
    }

    public void addProduct(Product prod) {
        products.add(prod);
    }

    public void updateProduct(Product prod) {
        int index = 0;
        for (int i = 0; i < products.size(); i++) {
            if (prod.getProductId() == products.get(i).getProductId()) {
                index = i;
            }
        }
        products.set(index, prod);
    }

    public void deleteProduct(int productId) {
        int index = 0;
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductId() == productId) {
                index = i;
            }
        }
        products.remove(index);
    }
}
