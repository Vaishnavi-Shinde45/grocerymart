package com.grocerymart.model;

public class Cart {

    private int cartId;
    private int userId;
    private int productId;
    private int quantity;
    private String imageUrl;
    private String category;
    private String productName;
    private double price;

    // Default Constructor
    public Cart() {}

    // Parameterized Constructor
    public Cart(int userId, int productId, int quantity) {
        this.userId = userId;
        this.productId = productId;
        this.quantity = quantity;
    }

    // Getters and Setters

    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public void setImageUrl(String imageUrl)
    {
    	this.imageUrl=imageUrl;
    }
    public String getImageUrl()
    {
    	return imageUrl;
    }
    
    public void setCategory(String category)
    {
    	this.category = category;
    }
    public String getCategory()
    {
    	return category;
    }
    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}