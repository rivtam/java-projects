package com.example.restaurantraterapp;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.List;

public class RestaurantViewModel extends ViewModel {

    private final MutableLiveData<List<Review>> reviews = new MutableLiveData<>(new ArrayList<>());

    public void addReview(Review review) {
        List<Review> currentReviews = reviews.getValue();
        if (currentReviews == null) {
            currentReviews = new ArrayList<>();
        }
        currentReviews.add(0, review);
        reviews.setValue(currentReviews);
    }

    public LiveData<List<Review>> getReviews() {
        return reviews;
    }
}
