package com.example.restaurantraterapp;

import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import java.util.List;

public class RestaurantFragment extends Fragment {

    private LinearLayout reviewsContainer;
    private TextView textReviewsHeading;
    private RestaurantViewModel viewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_restaurant, container, false);

        reviewsContainer = view.findViewById(R.id.reviewsContainer);
        textReviewsHeading = view.findViewById(R.id.textReviewsHeading);

        viewModel = new ViewModelProvider(requireActivity()).get(RestaurantViewModel.class);

        viewModel.getReviews().observe(getViewLifecycleOwner(), reviews -> {
            displayReviews(reviews);
        });

        return view;
    }

    private void displayReviews(List<Review> reviews) {
        reviewsContainer.removeAllViews();

        if (reviews == null || reviews.isEmpty()) {
            textReviewsHeading.setText("Recent Reviews");
            addNoReviewsCard();
            return;
        }

        float totalRating = 0;
        int count = Math.min(5, reviews.size());
        for (int i = 0; i < count; i++) {
            totalRating += reviews.get(i).getRating();
            addReviewCard(reviews.get(i));
        }

        float avgRating = totalRating / count;
        textReviewsHeading.setText(String.format("Recent Reviews (%.1f)", avgRating));
    }

    private void addNoReviewsCard() {
        CardView card = new CardView(getContext());
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 16);
        card.setLayoutParams(params);
        card.setRadius(12);
        card.setCardElevation(4);

        TextView textView = new TextView(getContext());
        textView.setText(R.string.no_rating_yet);
        textView.setTextSize(16);
        textView.setPadding(60, 60, 60, 60);
        textView.setGravity(android.view.Gravity.CENTER);

        card.addView(textView);
        reviewsContainer.addView(card);
    }

    private void addReviewCard(Review review) {
        CardView card = new CardView(getContext());
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 16);
        card.setLayoutParams(params);
        card.setRadius(12);
        card.setCardElevation(4);

        LinearLayout cardContent = new LinearLayout(getContext());
        cardContent.setOrientation(LinearLayout.VERTICAL);
        cardContent.setPadding(60, 60, 60, 60);

        TextView dishInfo = new TextView(getContext());
        dishInfo.setText(String.format("%s (%s)", review.getDishName(), review.getDishType()));
        dishInfo.setTextSize(16);
        dishInfo.setTextColor(getResources().getColor(R.color.slate, null));
        dishInfo.setTypeface(null, android.graphics.Typeface.BOLD);

        LinearLayout ratingRow = new LinearLayout(getContext());
        ratingRow.setOrientation(LinearLayout.HORIZONTAL);
        ratingRow.setPadding(0, 12, 0, 0);

        TextView starsView = new TextView(getContext());
        starsView.setText(getColoredStars(review.getRating()));
        starsView.setTextSize(20);

        ratingRow.addView(starsView);

        if (review.getComment() != null && !review.getComment().isEmpty()) {
            TextView commentView = new TextView(getContext());
            commentView.setText(String.format("  \"%s\"", review.getComment()));
            commentView.setTextSize(14);
            commentView.setTextColor(getResources().getColor(R.color.slate, null));
            commentView.setTypeface(null, android.graphics.Typeface.ITALIC);
            LinearLayout.LayoutParams commentParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            commentParams.setMargins(0, 8, 0, 0);
            commentView.setLayoutParams(commentParams);
            ratingRow.addView(commentView);
        }

        cardContent.addView(dishInfo);
        cardContent.addView(ratingRow);

        card.addView(cardContent);
        reviewsContainer.addView(card);
    }

    private SpannableString getColoredStars(float rating) {
        int filledStars = Math.round(rating);
        String starString = "★★★★★";
        SpannableString spannable = new SpannableString(starString);

        int starColor = getStarColor(rating);
        int greyColor = ContextCompat.getColor(getContext(), R.color.star_grey);

        for (int i = 0; i < 5; i++) {
            int color = i < filledStars ? starColor : greyColor;
            spannable.setSpan(new ForegroundColorSpan(color), i, i + 1, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        }

        return spannable;
    }

    private int getStarColor(float rating) {
        if (rating <= 2.0f) {
            return ContextCompat.getColor(getContext(), R.color.star_red);
        } else if (rating <= 3.5f) {
            return ContextCompat.getColor(getContext(), R.color.star_yellow);
        } else {
            return ContextCompat.getColor(getContext(), R.color.star_green);
        }
    }
}
