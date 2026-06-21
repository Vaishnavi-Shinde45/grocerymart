package com.grocerymart.model;

import java.util.Date;

public class Order {

    private int orderId;
    private int userId;
    private double totalAmount;
    private String status;
    private String address;
    private Date orderDate;

    // Default Constructor
    public Order() {}

    // Parameterized Constructor
    public Order(int userId, double totalAmount, String status, String address, Date orderDate) {
        this.userId = userId;
        this.totalAmount = totalAmount;
        this.status = status;
        this.address = address;
        this.orderDate = orderDate;
    }

    // Getters and Setters

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }
}