# RestaurantRaterApp

**Project Documentation**  
**Application Name:** RestaurantRaterApp  
**Project Type:** Android Mobile Application  
**Platform:** Android  
**Document Version:** 1.0  
**Date:** April 2026

---

## 1. Project Overview

### 1.1 Purpose

RestaurantRaterApp is a simple Android application designed to demonstrate fragment-based navigation, form input handling, and communication between screens using a shared `ViewModel`. The application allows a user to view restaurant information and rate a dish without leaving the main activity.

### 1.2 Problem Definition

Many mobile applications need to present related information across multiple screens while keeping navigation smooth and user input consistent. In this project, the problem is to design and implement an Android application that allows a user to view restaurant details and rate dishes in a structured, user-friendly way without moving between multiple activities.

The application must solve the following technical and user-interface challenges:

- Present restaurant information and dish-rating functionality in separate fragments
- Use a single `MainActivity` to host both fragments
- Support navigation between the fragments through a `BottomNavigationView`
- Switch between fragments using `FragmentManager` and `FragmentTransaction` without reloading the full activity
- Capture dish details through standard Android input controls such as `EditText`, `Spinner`, and `RatingBar`
- Display the submitted result immediately through a `Toast` message or `TextView`
- Share data between fragments so that the latest interaction remains visible and the user experience feels seamless

The solution to this problem is the `RestaurantRaterApp`, which demonstrates fragment-based Android design, shared state management, and responsive mobile UI interaction in a clear academic example.

### 1.3 Scope

The application provides two main functional areas:

- **Restaurant Information Screen** to display the restaurant name and address
- **Dish Rating Screen** to capture a dish name, dish type, and user rating

The app is intentionally lightweight and focuses on Android fundamentals such as:

- Fragment transactions
- Bottom navigation
- Shared state between fragments
- Material-based user interface components

### 1.4 Technology Stack

- **Programming Language:** Java
- **Framework:** Android SDK with AndroidX
- **UI Components:** Material Components and XML layouts
- **Architecture Support:** Android `ViewModel`
- **Build Tool:** Gradle Kotlin DSL
- **Minimum SDK:** 24
- **Target SDK:** 36

---

## 2. System Requirements

### 2.1 Functional Requirements

The application must:

- Open with a single `MainActivity`
- Display a `BottomNavigationView` with two navigation options
- Load `RestaurantFragment` to show the restaurant name and address
- Load `DishRatingFragment` to capture dish information
- Allow the user to:
  - Enter a dish name
  - Select a dish type from a `Spinner`
  - Select a rating from 1 to 5 using a `RatingBar`
- Display the entered rating result in the interface and as a `Toast`
- Share the latest dish rating result between fragments using a shared `ViewModel`
- Switch fragments using `FragmentManager` and `FragmentTransaction` without reloading the activity

### 2.2 Non-Functional Requirements

The application should:

- Be simple and easy to navigate
- Respond quickly to user interaction
- Maintain fragment state smoothly during navigation
- Use a clean, structured layout suitable for academic demonstration
- Compile and run reliably in Android Studio with the configured Gradle setup

---

## 3. Application Design

### 3.1 Screen Overview

The application consists of one activity and two fragments:

**1. MainActivity**
- Acts as the host activity
- Contains the fragment container
- Contains the `BottomNavigationView`
- Handles fragment switching

**2. RestaurantFragment**
- Displays restaurant name
- Displays restaurant address
- Observes the shared `ViewModel`
- Shows the latest submitted dish rating summary

**3. DishRatingFragment**
- Contains the user input form
- Accepts the dish name through an `EditText`
- Accepts the dish type through a `Spinner`
- Accepts the rating through a `RatingBar`
- Submits the result and updates shared state

### 3.2 Navigation Design

Navigation is implemented with `BottomNavigationView`. Selecting a menu item triggers fragment replacement logic inside `MainActivity`. Instead of launching separate activities, the application uses fragment transactions to show and hide fragments inside the same screen container. This approach keeps the experience smooth and avoids unnecessary activity recreation.

### 3.3 Data Sharing Strategy

The app uses a shared `RestaurantViewModel` scoped to `MainActivity`. This design allows both fragments to access the same UI state:

- `DishRatingFragment` updates the latest rating summary
- `RestaurantFragment` observes the shared data and displays the latest submitted result

This provides seamless communication without tightly coupling the fragments to each other.

---

## 4. System Architecture

### 4.1 Architectural Approach

The application follows a simple presentation-oriented Android architecture:

**Presentation Layer**
- `MainActivity`
- `RestaurantFragment`
- `DishRatingFragment`

**State Management Layer**
- `RestaurantViewModel`

**Resources Layer**
- XML layouts
- String resources
- Color resources
- Bottom navigation menu resources

This structure keeps UI logic separate from shared state handling and improves maintainability.

### 4.2 Package Structure

```text
/app/src/main/java/com/example/restaurantraterapp/
  MainActivity.java                - Hosts fragments and bottom navigation
  RestaurantFragment.java          - Displays restaurant details and latest rating
  DishRatingFragment.java          - Collects dish rating input
  RestaurantViewModel.java         - Shares rating summary between fragments

/app/src/main/res/layout/
  activity_main.xml                - Main activity layout with fragment container
  fragment_restaurant.xml          - Restaurant details screen layout
  fragment_dish_rating.xml         - Dish rating screen layout

/app/src/main/res/menu/
  bottom_nav_menu.xml              - Bottom navigation menu definition

/app/src/main/res/color/
  bottom_nav_colors.xml            - Navigation item color selector

/app/src/main/res/values/
  strings.xml                      - Application text resources
  colors.xml                       - Color palette
  themes.xml                       - Application theme
```

---

## 5. Key Features and Implementation

### 5.1 Bottom Navigation with Fragment Switching

`MainActivity` manages the app navigation using `FragmentManager` and `FragmentTransaction`. When the user selects an item from the bottom navigation bar:

1. The selected menu item is detected
2. The relevant fragment is created if needed
3. Existing fragments are hidden
4. The selected fragment is shown
5. The activity remains active throughout the interaction

This implementation satisfies the requirement to switch between fragments without reloading the whole activity.

### 5.2 Restaurant Details Display

`RestaurantFragment` displays:

- Restaurant name
- Restaurant address
- The latest dish rating summary

The restaurant details are passed into the fragment when it is created. This demonstrates the use of fragment arguments for initializing UI content.

### 5.3 Dish Rating Form

`DishRatingFragment` contains the required input controls:

- **EditText** for the dish name
- **Spinner** for dish type selection
- **RatingBar** for a 1 to 5 rating
- **Button** to submit the rating
- **TextView** to display the formatted result

When the button is clicked:

1. The app validates that the dish name is not empty
2. The selected dish type is read from the spinner
3. The numeric rating is read from the rating bar
4. A formatted summary string is created
5. The summary is displayed in the fragment
6. A `Toast` is shown
7. The shared `ViewModel` is updated

### 5.4 Shared ViewModel Communication

The shared `RestaurantViewModel` is the communication bridge between the two fragments. This approach was selected because it is:

- Cleaner than direct fragment-to-fragment references
- Safer during lifecycle changes
- Easier to maintain and extend

Using a shared `ViewModel` also aligns with current Android development practices for shared UI state.

---

## 6. Implementation Details

### 6.1 MainActivity

`MainActivity` is responsible for:

- Loading the initial fragment
- Setting up the bottom navigation listener
- Managing fragment transactions
- Preserving a single-activity user experience

### 6.2 RestaurantFragment

`RestaurantFragment` is responsible for:

- Reading restaurant details from fragment arguments
- Displaying restaurant information
- Observing `RestaurantViewModel`
- Updating the UI whenever a new dish rating is submitted

### 6.3 DishRatingFragment

`DishRatingFragment` is responsible for:

- Initializing the spinner from string-array resources
- Capturing user input
- Validating form input
- Displaying the generated rating summary
- Updating shared state through the `ViewModel`

### 6.4 Resource Management

Application strings, color values, and menu items are stored in Android resource files. This keeps the project organized and improves maintainability by reducing hardcoded UI values in Java classes.

---

## 7. Testing

### 7.1 Test Scenarios Executed

The following scenarios were verified during implementation:

- `MainActivity` launches successfully
- Bottom navigation switches between `RestaurantFragment` and `DishRatingFragment`
- Restaurant name and address display correctly
- Spinner loads dish types correctly
- Rating bar accepts values from 1 to 5
- Empty dish name input shows a validation error
- Valid dish input displays the formatted summary in the `TextView`
- Valid dish input displays the formatted summary as a `Toast`
- Submitted rating updates the shared `ViewModel`
- `RestaurantFragment` displays the latest submitted rating summary

### 7.2 Build Verification

The project was verified with the following Gradle command:

```bash
./gradlew assembleDebug
```

The debug build completed successfully after configuring Gradle to use a local Java 17 installation required by the Android Gradle Plugin.

### 7.3 Known Limitations

- Restaurant details are currently hardcoded
- Dish ratings are stored only in memory and are not persisted after the app is closed
- The application currently supports a single restaurant only
- No database or cloud backend is included
- No automated UI tests have been added yet

---

## 8. Installation and Setup

### 8.1 Development Environment

To run the project, the following are required:

- Android Studio
- Android SDK configured for the project
- JDK 17 for Gradle and Android Gradle Plugin compatibility

### 8.2 Setup Steps

1. Open the project in Android Studio
2. Allow Gradle to sync dependencies
3. Ensure the project uses JDK 17 for Gradle
4. Build the project
5. Run the app on an emulator or Android device

### 8.3 Build Command

```bash
./gradlew assembleDebug
```

---

## 9. User Guide

### 9.1 Viewing Restaurant Information

1. Launch the app
2. The restaurant screen opens from the bottom navigation
3. View the restaurant name and address
4. If a dish has already been rated, the latest rating summary will also be shown

### 9.2 Rating a Dish

1. Tap **Rate Dish** in the bottom navigation
2. Enter the dish name
3. Select the dish type from the spinner
4. Choose a rating using the rating bar
5. Tap **Show Rating**
6. View the result in the text area and in the toast message

### 9.3 Viewing Shared Result

1. After rating a dish, return to the **Restaurant** tab
2. The latest dish rating summary will be displayed under the restaurant details

---

## 10. Conclusion

RestaurantRaterApp demonstrates core Android development concepts in a focused and structured way. The project shows how a single activity can host multiple fragments, how bottom navigation can control screen flow, and how shared state can be managed using a `ViewModel`.

From a software design perspective, the project applies:

- Fragment-based UI composition
- Shared state management
- Structured Android resource usage
- Clear separation between UI and state logic

The current version is suitable for demonstration, coursework, and further extension. Future improvements could include persistent storage, multiple restaurant support, user accounts, and a history of dish ratings.

---

**End of Documentation**
