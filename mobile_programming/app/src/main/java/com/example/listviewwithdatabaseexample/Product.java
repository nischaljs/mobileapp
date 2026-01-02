package com.example.listviewwithdatabaseexample;

public class Product {

    private int pCode;
    private String name;
    private int quantity;

    // Default constructor
    public Product() {
        this.pCode = 0;
        this.name = "";
        this.quantity = 0;
    }

    // Parameterized constructor
    public Product(int pCode, String name, int quantity) {
        this.pCode = pCode;
        this.name = name;
        this.quantity = quantity;
    }

    // Getter & Setter for pCode
    public int getProductCode() {
        return pCode;
    }

    public void setProductCode(int pCode) {
        this.pCode = pCode;
    }

    // Getter & Setter for name
    public String getProductName() {
        return name;
    }

    public void setProductName(String name) {
        this.name = name;
    }

    // Getter & Setter for quantity
    public int getProductQty() {
        return quantity;
    }

    public void setProductQty(int quantity) {
        this.quantity = quantity;
    }
}
