package com.example.restaurantraterapp;

public class Review {
    private String dishName;
    private String dishType;
    private float rating;
    private String comment;

    public Review(String dishName, String dishType, float rating, String comment) {
        this.dishName = dishName;
        this.dishType = dishType;
        this.rating = rating;
        this.comment = comment;
    }

    public String getDishName() {
        return dishName;
    }

    public String getDishType() {
        return dishType;
    }

    public float getRating() {
        return rating;
    }

    public String getComment() {
        return comment;
    }

    public String getFormattedReview() {
        if (comment == null || comment.isEmpty()) {
            return String.format("%s (%s) - %.1f/5", dishName, dishType, rating);
        }
        return String.format("%s (%s) - %.1f/5\n\"%s\"", dishName, dishType, rating, comment);
    }
}
