package com.watchcart.dto;

import java.math.BigDecimal;

public class WatchResponse {

    private Long id;
    private String name;
    private String brand;
    private BigDecimal price;
    private String description;
    private String imageUrl;
    private Integer stock;
    private Boolean featured;
    private Long categoryId;
    private String categoryName;

    public WatchResponse(Long id, String name, String brand, BigDecimal price, String description,
                         String imageUrl, Integer stock, Boolean featured,
                         Long categoryId, String categoryName) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.description = description;
        this.imageUrl = imageUrl;
        this.stock = stock;
        this.featured = featured;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public Integer getStock() {
        return stock;
    }

    public Boolean getFeatured() {
        return featured;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }
}
