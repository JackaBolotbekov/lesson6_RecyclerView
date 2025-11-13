package com.egyptdes.recyclerview;

public class Product {
    private final String title;
    private final String description;
    private final String imageUrl;
    private final String price; //

    public Product(String title, String description, String imageUrl, String price) {
        this.title = title;
        this.description = description;
        this.imageUrl = imageUrl;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public String getPrice() {
        return price;
    }
}

