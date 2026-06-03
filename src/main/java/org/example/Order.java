package org.example;

import java.time.LocalDate;

public class Order {

    private Long id;
    private String orderNumber;
    private LocalDate createdAt;
    private double totalAmount;

    public Order() {
    }

    public Order(Long id,
                 String orderNumber,
                 LocalDate createdAt,
                 double totalAmount) {

        this.id = id;
        this.orderNumber = orderNumber;
        this.createdAt = createdAt;
        this.totalAmount = totalAmount;
    }

    public Long getId() {
        return id;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}