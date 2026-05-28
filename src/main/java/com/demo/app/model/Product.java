package com.demo.app.model;

public class Product {

    private int productId;
    private String productName;
    private int productPrice;

    public Product() {

    }

    public Product(int id, String name, int price) {
        this.productId = id;
        this.productName = name;
        this.productPrice = price;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public void setProductPrice(int productPrice) {
        this.productPrice = productPrice;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public int getProductPrice() {
        return productPrice;
    }

}
