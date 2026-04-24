package com.example.contactmanagementapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.widget.Button;
import android.widget.Toast;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class MainActivity extends AppCompatActivity {

    private TextInputLayout nameInputLayout, phoneInputLayout, emailInputLayout;
    private TextInputEditText nameEditText, phoneEditText, emailEditText;
    private ToggleButton toggleEditMode;
    private MaterialButton saveButton;
    private SharedPreferences contactData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInputLayout = findViewById(R.id.nameInputLayout);
        phoneInputLayout = findViewById(R.id.phoneInputLayout);
        emailInputLayout = findViewById(R.id.emailInputLayout);
        nameEditText = findViewById(R.id.nameEditText);
        phoneEditText = findViewById(R.id.phoneEditText);
        emailEditText = findViewById(R.id.emailEditText);
        toggleEditMode = findViewById(R.id.toggleEditMode);
        saveButton = findViewById(R.id.saveButton);

        contactData = getSharedPreferences("ContactData", MODE_PRIVATE);

        loadContactData();
        setEditMode(false);

        toggleEditMode.setOnCheckedChangeListener((button, isChecked) -> {
            setEditMode(isChecked);
        });

        saveButton.setOnClickListener(view -> saveContact());

        addErrorClearingWatcher(nameEditText, nameInputLayout);
        addErrorClearingWatcher(phoneEditText, phoneInputLayout);
        addErrorClearingWatcher(emailEditText, emailInputLayout);
    }

    private void addErrorClearingWatcher(TextInputEditText editText, TextInputLayout layout) {
        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                layout.setError(null);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    private void setEditMode(boolean enabled) {
        nameEditText.setEnabled(enabled);
        phoneEditText.setEnabled(enabled);
        emailEditText.setEnabled(enabled);
        saveButton.setEnabled(enabled);

        float alpha = enabled ? 1.0f : 0.5f;
        nameEditText.setAlpha(alpha);
        phoneEditText.setAlpha(alpha);
        emailEditText.setAlpha(alpha);
    }

    private void loadContactData() {
        String name = contactData.getString("name", "");
        String phone = contactData.getString("phone", "");
        String email = contactData.getString("email", "");

        nameEditText.setText(name);
        phoneEditText.setText(phone);
        emailEditText.setText(email);
    }

    private void saveContact() {
        nameInputLayout.setError(null);
        phoneInputLayout.setError(null);
        emailInputLayout.setError(null);

        String name = nameEditText.getText().toString().trim();
        String phone = phoneEditText.getText().toString().trim();
        String email = emailEditText.getText().toString().trim();

        boolean isValid = true;

        if (!name.matches("[a-zA-Z ]+")) {
            nameInputLayout.setError("Only letters allowed");
            isValid = false;
        }

        if (!phone.matches("\\d{10}")) {
            phoneInputLayout.setError("Enter 10 digit number");
            isValid = false;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailInputLayout.setError("Invalid email");
            isValid = false;
        }

        if (isValid) {
            SharedPreferences.Editor editor = contactData.edit();
            editor.putString("name", name);
            editor.putString("phone", phone);
            editor.putString("email", email);
            editor.apply();

            Toast.makeText(this, "Contact saved successfully!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Fix errors first", Toast.LENGTH_SHORT).show();
        }
    }
}
