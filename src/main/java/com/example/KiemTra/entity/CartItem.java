package com.example.KiemTra.entity;

import com.example.KiemTra.entity.Product;

public class CartItem {

    private Product product;
    private int quantity;

    // Constructor rỗng
    public CartItem() {
    }

    // Constructor có tham số
    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    // Getter Product
    public Product getProduct() {
        return product;
    }

    // Setter Product
    public void setProduct(Product product) {
        this.product = product;
    }

    // Getter Quantity
    public int getQuantity() {
        return quantity;
    }

    // Setter Quantity
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Tính tổng tiền
    public double getTotal() {
        return product.getPrice() * quantity;
    }
}