# Restaurant Rater App - Project Report

**Student:** NKUNA RT (402308997)
**Course:** PROGRAMMING 732
**Date:** April 2026

---

## 1. Introduction

This project is an Android mobile application that demonstrates fragment-based navigation and communication between screens. The app allows users to view restaurant information and rate dishes using a simple form with EditText, Spinner, and RatingBar components.

### Technologies Used
- **Language:** Java
- **Platform:** Android (Min SDK 24, Target SDK 36)
- **UI:** Material Design Components, Fragments
- **Navigation:** BottomNavigationView
- **State Management:** ViewModel and LiveData

---

## 2. Application Features

The app includes the following features:

1. **Single Activity with Two Fragments:**
   - RestaurantFragment - displays restaurant details
   - DishRatingFragment - allows users to rate dishes

2. **Bottom Navigation** to switch between fragments smoothly

3. **Dish Rating Form** with:
   - EditText for dish name
   - Spinner for dish type selection
   - RatingBar for 1-5 star rating

4. **Shared ViewModel** to pass rating data between fragments

5. **Immediate feedback** through Toast messages and on-screen display

---

## 3. How the App Works

### Step 1: App Startup
When the app launches, MainActivity loads and displays RestaurantFragment by default. The bottom navigation shows two options: "Restaurant" and "Rate Dish".

### Step 2: Viewing Restaurant Information
The Restaurant screen shows:
- Restaurant name ("Richards' Palace")
- Restaurant address
- Latest dish rating (if any)

### Step 3: Rating a Dish
The user taps "Rate Dish" in the bottom navigation. The app switches to DishRatingFragment which contains:
- A text field to enter the dish name
- A dropdown spinner with dish types (Entree, Main Course, Dessert, Beverage, Side)
- A rating bar to select 1-5 stars
- A "Show Rating" button
- A result display area

### Step 4: Submitting a Rating
When the user fills in the form and clicks "Show Rating":
1. The app validates that the dish name is not empty
2. The app reads the selected dish type and rating
3. A formatted summary appears on screen
4. A Toast message shows the rating
5. The ViewModel is updated with the new rating

### Step 5: Viewing Shared Data
The user can switch back to the Restaurant tab and see the latest rating displayed under "Latest Rating".

---

## 4. Project Structure

The project follows standard Android structure:

```
Q3-restaurantRaterApp/
│
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/restaurantraterapp/
│   │   │   │   ├── MainActivity.java
│   │   │   │   ├── RestaurantFragment.java
│   │   │   │   ├── DishRatingFragment.java
│   │   │   │   └── RestaurantViewModel.java
│   │   │   │
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   ├── activity_main.xml
│   │   │   │   │   ├── fragment_restaurant.xml
│   │   │   │   │   └── fragment_dish_rating.xml
│   │   │   │   │
│   │   │   │   ├── menu/
│   │   │   │   │   └── bottom_nav_menu.xml
│   │   │   │   │
│   │   │   │   └── values/
│   │   │   │       ├── colors.xml
│   │   │   │       └── strings.xml
│   │   │   │
│   │   │   └── AndroidManifest.xml
│   │
│   └── build.gradle
│
└── build.gradle
```

### Key Files:

| File | Purpose |
|------|---------|
| MainActivity.java | Hosts fragments and manages bottom navigation |
| RestaurantFragment.java | Displays restaurant info and latest rating |
| DishRatingFragment.java | Handles dish rating form and input |
| RestaurantViewModel.java | Shares data between fragments |
| activity_main.xml | Main layout with fragment container and bottom nav |
| fragment_restaurant.xml | Restaurant details UI |
| fragment_dish_rating.xml | Rating form UI |
| bottom_nav_menu.xml | Bottom navigation menu items |

---

## 5. Code Structure

### MainActivity.java (45 lines)

Manages the app navigation:
- Sets up BottomNavigationView
- Handles fragment switching using FragmentManager
- Creates shared ViewModel instance
- Loads RestaurantFragment on startup

**Key Methods:**
- `onCreate()` - Initializes UI and navigation
- `loadFragment()` - Replaces current fragment

---

### RestaurantFragment.java (32 lines)

Displays restaurant information:
- Shows restaurant name and address
- Observes ViewModel for latest rating updates
- Updates UI when new rating is submitted

**Key Methods:**
- `onCreateView()` - Inflates layout and sets up observer

---

### DishRatingFragment.java (70 lines)

Handles the rating form:
- Sets up Spinner with dish types from string-array
- Reads user input from EditText and RatingBar
- Validates dish name is not empty
- Displays result and updates ViewModel

**Key Methods:**
- `onCreateView()` - Sets up UI components and spinner adapter
- `submitRating()` - Validates input and submits rating

---

### RestaurantViewModel.java (16 lines)

Manages shared state:
- Holds latest rating as LiveData
- Allows fragments to observe changes
- Simple getter and setter methods

---

## 6. Fragment Communication

The app uses **SharedViewModel** pattern for communication between fragments:

1. **DishRatingFragment** updates the ViewModel when a rating is submitted
2. **RestaurantFragment** observes the ViewModel and automatically updates when data changes
3. Both fragments get the same ViewModel instance from MainActivity
4. This keeps fragments independent and loosely coupled

**Why use ViewModel?**
- Survives configuration changes (screen rotation)
- Cleaner than passing data between fragments directly
- Standard Android architecture pattern

---

## 7. UI Design

### Color Scheme
The app uses a warm, restaurant-themed palette:
- **Terracotta** (#B55239) - primary color for headings and buttons
- **Olive** (#53624B) - accent color for labels and navigation
- **Cream** (#F7F1E8) - background color
- **Slate** (#2F3A3B) - text color

### Material Design Elements
- TextInputLayout with floating labels
- CardView for elevated content sections
- MaterialButton with rounded corners
- Clean spacing (24dp padding, 16dp margins)

---

## 8. Testing

The app was tested for:

✓ MainActivity launches successfully
✓ Bottom navigation switches between fragments
✓ Restaurant information displays correctly
✓ Spinner loads dish types from resources
✓ RatingBar accepts ratings from 1-5 stars
✓ Empty dish name shows validation error
✓ Valid input displays formatted result
✓ Toast message appears with rating summary
✓ ViewModel updates when rating is submitted
✓ RestaurantFragment shows latest rating after submission

---

## 9. Key Concepts Demonstrated

This project demonstrates important Android development concepts:

1. **Fragment-Based Architecture**
   - Single activity with multiple fragments
   - Fragment transactions and navigation
   - Fragment lifecycle management

2. **Bottom Navigation**
   - Material BottomNavigationView component
   - Menu resource files
   - Item selection handling

3. **Shared ViewModel**
   - LiveData observation
   - Activity-scoped ViewModel
   - Fragment communication

4. **Android Input Controls**
   - EditText for text input
   - Spinner with ArrayAdapter
   - RatingBar for star ratings

5. **Material Design**
   - TextInputLayout
   - CardView
   - MaterialButton
   - Clean, modern UI

---

## 10. Conclusion

The Restaurant Rater App successfully demonstrates fragment-based Android development with shared state management. The app provides a clean user experience while keeping the code simple and maintainable.

**Key Achievements:**
- Single activity hosting multiple fragments
- Smooth navigation with BottomNavigationView
- Proper fragment communication using ViewModel
- Material Design implementation
- Form validation and user feedback

The current version is suitable for demonstration and can be extended with features like persistent storage, multiple restaurants, and rating history.

---

**Total Lines of Code:** 163 lines (MainActivity: 45, RestaurantFragment: 32, DishRatingFragment: 70, ViewModel: 16)
