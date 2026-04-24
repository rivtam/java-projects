# Contact Management App - Project Report

**Student:** NKUNA RT (402308997)
**Course:** PROGRAMMING 732
**Date:** April 2026

---

## 1. Introduction

This project is an Android mobile application that allows users to save and manage a single contact with a name, phone number, and email address. The app uses Material Design components and stores data locally on the device.

### Technologies Used
- **Language:** Java
- **Platform:** Android (Min SDK 24, Target SDK 36)
- **UI:** Material Design Components
- **Storage:** SharedPreferences

---

## 2. Application Features

The app includes the following features:

1. **Three input fields** for contact information:
   - Name (letters only)
   - Phone number (10 digits)
   - Email address (valid email format)

2. **Toggle button** to switch between:
   - View Mode (fields disabled, read-only)
   - Edit Mode (fields enabled for editing)

3. **Save button** that:
   - Validates all input fields
   - Shows error messages on invalid data
   - Saves valid data to device storage

4. **Real-time error feedback:**
   - Errors appear when validation fails
   - Errors disappear automatically when user starts typing

---

## 3. Validation Rules

The app validates user input before saving:

| Field | Rule | Error Message |
|-------|------|---------------|
| Name | Only letters and spaces | "Only letters allowed" |
| Phone | Exactly 10 digits | "Enter 10 digit number" |
| Email | Valid email pattern | "Invalid email" |

If any field is invalid, the app shows a toast message: "Fix errors first"

When all data is valid and saved, the app shows: "Contact saved successfully!"

---

## 4. User Interface Design

The main screen contains:

- **Header:** "My Contact" title with colored underline
- **Toggle Button:** Positioned at top-right to switch between view/edit modes
- **Three Material TextInputLayout fields** with floating labels
- **Save Button:** Large button at the bottom

### Color Scheme
- Primary Blue (#2196F3)
- Orange Accent (#FF5722)
- Light Gray Background (#F5F5F5)

---

## 5. How the App Works

### Step 1: App Startup
When the app opens, it loads any previously saved contact data from SharedPreferences. All fields start in View Mode (disabled).

### Step 2: Editing Contact
The user clicks the toggle button to enable Edit Mode. The fields become editable and the Save button is enabled.

### Step 3: Entering Data
As the user types in each field, any previous error messages automatically disappear.

### Step 4: Saving Contact
When the user clicks "Save Contact":
1. The app validates all three fields
2. If any field is invalid, error messages appear
3. If all fields are valid, the data is saved to SharedPreferences
4. A success message appears

### Step 5: Viewing Contact
The user can toggle back to View Mode to see the saved information without accidentally editing it.

---

## 6. Project Structure

The project follows the standard Android application structure:

```
Q2-contactManagementApplication/
│
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/contactmanagementapp/
│   │   │   │   └── MainActivity.java
│   │   │   │
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   └── activity_main.xml
│   │   │   │   │
│   │   │   │   ├── values/
│   │   │   │   │   ├── colors.xml
│   │   │   │   │   ├── strings.xml
│   │   │   │   │   └── themes.xml
│   │   │   │   │
│   │   │   │   ├── drawable/
│   │   │   │   └── mipmap/
│   │   │   │
│   │   │   └── AndroidManifest.xml
│   │   │
│   │   ├── androidTest/
│   │   └── test/
│   │
│   └── build.gradle
│
├── gradle/
└── build.gradle
```

### Key Files:

| File | Purpose |
|------|---------|
| MainActivity.java | Main activity containing all app logic |
| activity_main.xml | UI layout with input fields and buttons |
| colors.xml | Color definitions for the app theme |
| strings.xml | String resources |
| themes.xml | App theme configuration |
| AndroidManifest.xml | App configuration and permissions |
| build.gradle | Build configuration and dependencies |

---

## 7. Code Structure

### MainActivity.java (133 lines)

The main activity handles all app functionality:

**Key Components:**
- `TextInputLayout` and `TextInputEditText` - for the three input fields
- `ToggleButton` - to switch between view and edit modes
- `MaterialButton` - for the save button
- `SharedPreferences` - for data storage

**Key Methods:**
1. `onCreate()` - Sets up the UI and loads saved data
2. `addErrorClearingWatcher()` - Adds listeners to clear errors when typing
3. `setEditMode()` - Enables or disables fields based on mode
4. `loadContactData()` - Retrieves saved data from SharedPreferences
5. `saveContact()` - Validates and saves contact information

**TextWatcher Implementation:**
The app uses `TextWatcher` to listen for text changes in each field. When the user starts typing, the `onTextChanged()` method automatically clears any error message using `layout.setError(null)`.

---

### activity_main.xml (105 lines)

The layout file defines the visual structure using:
- `ScrollView` - allows scrolling if screen is small
- `LinearLayout` - arranges items vertically
- Three `TextInputLayout` components wrapping `TextInputEditText` fields
- `ToggleButton` for mode switching
- `MaterialButton` for saving

---

## 8. Data Persistence

The app uses Android's `SharedPreferences` to store data locally. This is a simple key-value storage system.

**Storage Keys:**
```
"name"  -> contact name
"phone" -> contact phone number
"email" -> contact email address
```

**How it works:**
1. Data is saved when the user clicks Save (after validation)
2. Data is loaded automatically when the app starts
3. Data remains on the device even after closing the app

---

## 9. Material Design Implementation

The app demonstrates proper Material Design usage:

1. **TextInputLayout** - Provides floating label animation and built-in error display
2. **Material Colors** - Uses a consistent color scheme
3. **Proper Spacing** - 16-24dp margins between elements
4. **Rounded Corners** - 12dp corner radius on save button
5. **Visual Feedback** - Immediate error display and toast messages

---

## 10. Testing

The app was tested for:

✓ Data persists after closing and reopening app
✓ Toggle button correctly enables/disables fields
✓ Name validation rejects numbers and special characters
✓ Phone validation requires exactly 10 digits
✓ Email validation requires valid email format
✓ Errors clear automatically when user types
✓ Save button only saves valid data
✓ Toast messages appear for success and errors

---

## 11. Conclusion

This Contact Management App successfully demonstrates the key Android development concepts required:

- Material Design TextInputLayout components with floating labels
- ToggleButton for dynamic UI control
- Input validation with automatic error clearing
- SharedPreferences for data persistence
- Proper user feedback through error messages and toasts

The app provides a simple but polished user experience while keeping the code clean and easy to understand.

---

## Code Appendix

### colors.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="black">#FF000000</color>
    <color name="white">#FFFFFFFF</color>
    <color name="primary">#2196F3</color>
    <color name="accent">#FF5722</color>
    <color name="background">#F5F5F5</color>
</resources>
```

*Full code for MainActivity.java and activity_main.xml included in separate files.*

---

**Total Lines of Code:** 238 lines (MainActivity: 133, Layout: 105)
