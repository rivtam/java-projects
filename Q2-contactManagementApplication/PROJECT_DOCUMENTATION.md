# Contact Management App

**Student:** NKUNA RT (402308997)  
**Course:** PROGRAMMING 732  
**Date:** April 2026  
**Document Version:** 1.0

---

## 1. Project Overview

### 1.1 Purpose

This project is an Android mobile application for capturing and managing basic contact information. It allows a user to view, edit, validate, and save a contact's name, phone number, and email address on the device.

### 1.2 Problem Definition

Many users need a lightweight mobile solution for storing basic contact details without relying on a complex address book system or external online services. In small-scale scenarios, users often need to capture a single contact profile, review saved information, update it when necessary, and receive clear feedback when entered data is invalid. Without proper validation and persistence, incorrect contact details can easily be stored, reducing the reliability and usefulness of the application.

The problem addressed by this project is the design and implementation of a simple Android-based contact management application that provides a structured and user-friendly interface for entering a contact name, phone number, and email address. The application must use Material Design input components with floating labels and built-in error support, allow the user to switch between view mode and edit mode, validate all entered data before saving, and persist the information locally using `SharedPreferences`.

To solve this problem effectively, the system must ensure that:

- The contact name contains alphabetic characters only
- The phone number follows a valid numeric format with the required length
- The email address matches a valid email pattern
- Validation errors are shown immediately and cleared when corrected
- Data is saved locally and reloaded when the application is opened again
- The interface provides clear user feedback through field errors and toast messages

### 1.3 Scope

The current version of the system focuses on a single-contact profile workflow. The app supports:

- Viewing previously saved contact details
- Switching between view mode and edit mode
- Editing contact name, phone number, and email address
- Validating user input before saving
- Persisting contact data locally on the device

### 1.4 Technology Stack

- **Programming Language:** Java 11
- **Platform:** Android
- **Minimum SDK:** Android 7.0 (API 24)
- **Target SDK:** Android 16 / API 36
- **UI Framework:** Android Views with Material Components
- **Persistence:** SharedPreferences
- **Build Tool:** Gradle
- **IDE:** Android Studio

---

## 2. System Requirements

### 2.1 Functional Requirements

The application must:

- Display input fields for contact name, phone number, and email address
- Load previously saved contact information when the app starts
- Keep fields disabled by default in view mode
- Allow the user to enable editing through a toggle button
- Validate the name so that it contains letters and spaces only
- Validate the phone number so that it contains exactly 10 digits
- Validate the email address using Android's built-in email pattern
- Save valid contact information locally on the device
- Display feedback messages for success or validation errors

### 2.2 Non-Functional Requirements

- The interface should be simple and easy to use
- Input validation should prevent invalid records from being saved
- Data should remain available after the app is closed and reopened
- The app should respond quickly for normal user interactions
- The design should follow standard Android and Material Design practices

---

## 3. Data Design

### 3.1 Data Storage Overview

The system does not currently use a database. Instead, it stores contact information locally using `SharedPreferences` under the preference file name `ContactData`.

### 3.2 Stored Data Items

The following key-value pairs are saved:

```text
name   -> Contact name
phone  -> Contact phone number
email  -> Contact email address
```

### 3.3 Persistence Behavior

- Data is written when the user presses the **Save Contact** button and all validations pass
- Data is restored automatically during app startup
- Data remains stored on the device until it is overwritten or the app data is cleared

---

## 4. System Architecture

### 4.1 Design Approach

The application uses a simple single-activity architecture suitable for a small mobile application. The logic is concentrated in `MainActivity`, which coordinates:

- User interface setup
- Input field enable/disable behavior
- Validation logic
- Local data persistence

### 4.2 Main Components

**Presentation Layer**

- `MainActivity` displays the screen and handles user interaction
- `activity_main.xml` defines the visual layout using a `ScrollView`, `LinearLayout`, `TextInputLayout`, `TextInputEditText`, `ToggleButton`, and `Button`

**Validation Layer**

- Name validation uses a regular expression: letters and spaces only
- Phone validation uses a regular expression requiring exactly 10 digits
- Email validation uses `Patterns.EMAIL_ADDRESS`

**Persistence Layer**

- `SharedPreferences` stores and retrieves the saved contact data

### 4.3 Package Structure

```text
/app/src/main/
  AndroidManifest.xml                  - App manifest and launcher activity

/app/src/main/res/
  /values
    strings.xml                        - App name string
    colors.xml                         - Color definitions
    themes.xml                         - App theme definitions

  /xml
    backup_rules.xml                   - Backup configuration
    data_extraction_rules.xml          - Data extraction configuration

/app/build/intermediates/.../
  layout/activity_main.xml             - Main contact form layout used in the build

/app/build/intermediates/javac/.../
  MainActivity.class                   - Compiled activity containing app logic
```

---

## 5. User Interface and Workflow

### 5.1 Main Screen

The main screen contains:

- A text field for the contact name
- A text field for the phone number
- A text field for the email address
- A toggle button for switching between view mode and edit mode
- A save button for storing validated data

### 5.2 Application Flow

1. The app launches into `MainActivity`
2. Previously saved contact data is loaded from `SharedPreferences`
3. Input fields are disabled by default
4. The user enables edit mode using the toggle button
5. The user updates the contact details
6. The user presses **Save Contact**
7. The app validates all inputs
8. If validation passes, the data is saved locally and a success message is shown
9. If validation fails, field-level errors and a toast message are displayed

---

## 6. Validation Rules

### 6.1 Name Validation

- The name must contain letters and spaces only
- Invalid input shows the error message: `Only letters allowed`

### 6.2 Phone Validation

- The phone number must contain exactly 10 numeric digits
- Invalid input shows the error message: `Enter 10 digit number`

### 6.3 Email Validation

- The email address must match Android's standard email pattern
- Invalid input shows the error message: `Invalid email`

### 6.4 Save Protection

- If any field is invalid, the app does not save the data
- A toast message is shown: `Fix errors first`

---

## 7. Key Features and Implementation

### 7.1 Local Contact Persistence

The app uses `SharedPreferences` to save the contact details directly on the device. This makes the application lightweight and removes the need for an external database or internet connection.

### 7.2 Edit/View Mode Control

The toggle button controls whether the text fields and save button are enabled. This improves usability by separating read-only viewing from editing.

### 7.3 Material Input Components

The app uses `TextInputLayout` and `TextInputEditText` from Material Components to provide a cleaner interface and inline validation feedback.

### 7.4 User Feedback

The system gives immediate feedback through:

- Field-level error messages for invalid input
- A success toast after saving valid data
- A warning toast when the user attempts to save invalid data

---

## 8. Build and Deployment Information

### 8.1 Build Configuration

- **Application ID:** `com.example.contactmanagementapp`
- **Version Code:** `1`
- **Version Name:** `1.0`
- **Compile SDK:** `36`
- **Min SDK:** `24`
- **Target SDK:** `36`

### 8.2 Dependencies

The project uses:

- AndroidX AppCompat
- AndroidX Activity
- AndroidX ConstraintLayout
- Google Material Components
- JUnit for unit testing
- AndroidX Test and Espresso for instrumented testing

### 8.3 Running the Application

To run the project:

1. Open the project in Android Studio
2. Allow Gradle sync to complete
3. Connect an Android device or start an emulator
4. Build and run the app

---

## 9. Limitations and Future Improvements

### 9.1 Current Limitations

- The app currently stores only one contact profile
- There is no list view for multiple contacts
- There is no database integration
- There is no search, delete, or update history feature

### 9.2 Recommended Future Enhancements

- Add support for multiple contacts using SQLite or Room
- Introduce a RecyclerView for contact listing
- Add edit, delete, and search features
- Add profile pictures and additional contact fields
- Improve architecture by separating UI, validation, and persistence into different classes

---

## 10. Conclusion

The Contact Management App is a simple Android application that demonstrates core mobile development concepts such as form design, user input validation, state control, and local data persistence. Although the current version is intentionally small in scope, it provides a solid foundation for expanding into a more complete contact management system in future iterations.
