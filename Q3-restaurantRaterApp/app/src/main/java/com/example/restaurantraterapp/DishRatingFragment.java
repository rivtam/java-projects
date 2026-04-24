package com.example.restaurantraterapp;

import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class DishRatingFragment extends Fragment {

    private TextInputEditText editDishName;
    private TextInputEditText editComment;
    private Spinner spinnerDishType;
    private RatingBar ratingBar;
    private MaterialButton btnSubmitRating;
    private TextView textRatingResult;
    private RestaurantViewModel viewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dish_rating, container, false);

        editDishName = view.findViewById(R.id.editDishName);
        editComment = view.findViewById(R.id.editComment);
        spinnerDishType = view.findViewById(R.id.spinnerDishType);
        ratingBar = view.findViewById(R.id.ratingBar);
        btnSubmitRating = view.findViewById(R.id.btnSubmitRating);
        textRatingResult = view.findViewById(R.id.textRatingResult);

        viewModel = new ViewModelProvider(requireActivity()).get(RestaurantViewModel.class);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                getContext(),
                R.array.dish_types,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDishType.setAdapter(adapter);

        btnSubmitRating.setOnClickListener(v -> submitRating());

        return view;
    }

    private void submitRating() {
        String dishName = editDishName.getText().toString().trim();
        String comment = editComment.getText().toString().trim();

        if (dishName.isEmpty()) {
            Toast.makeText(getContext(), "Please enter a dish name", Toast.LENGTH_SHORT).show();
            return;
        }

        String dishType = spinnerDishType.getSelectedItem().toString();
        float rating = ratingBar.getRating();

        Review review = new Review(dishName, dishType, rating, comment);
        String result = review.getFormattedReview();

        textRatingResult.setText(result);
        viewModel.addReview(review);

        Toast.makeText(getContext(), "Review added successfully!", Toast.LENGTH_SHORT).show();

        editDishName.setText("");
        editComment.setText("");
        ratingBar.setRating(3.0f);
    }
}
