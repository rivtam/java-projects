# Business Inventory Management System

**Application Name:** StockPilot Pro  
**Platform:** Android  
**Document Date:** April 24, 2026  
**Document Version:** 1.0

---

## 1. Project Overview

### 1.0 Problem Definition

Many small and medium-sized businesses still manage inventory and sales using manual books, spreadsheets, or disconnected tools. This creates operational problems such as inaccurate stock records, delayed sales capture, poor visibility into low-stock items, and difficulty producing reliable business reports. In practice, these weaknesses can lead to stock shortages, overstocking, lost sales, and poor decision-making because the business does not have timely access to correct inventory and sales information.

The problem addressed by this project is the lack of a simple, professional, mobile-based system that can centralize inventory control, sales recording, stock monitoring, and reporting in one application. A business needs a solution that can store product information, support full inventory CRUD operations, update stock automatically during sales transactions, alert users when stock becomes low, and generate useful daily and weekly reports from real operational data.

From a software development perspective, the problem also includes demonstrating advanced Android application design. The system must therefore provide structured navigation across the main functional areas of the business, use a robust SQLite database, implement professional UI components such as RecyclerView, Spinner, DatePicker, dialogs, and progress indicators, and maintain consistent branding and theming across all screens.

This project solves the problem by delivering an Android-based Business Inventory Management System with four integrated modules: Dashboard, Inventory, Sales, and Reports. The solution provides real-time stock handling, analytical reporting, user preferences, CSV export, and a polished mobile user experience suitable for academic demonstration and practical small-business use.

### 1.1 Purpose

StockPilot Pro is a mobile business inventory management application built for Android. The system is designed to help small and medium-sized businesses manage product stock, record daily sales, monitor low-stock items, and generate basic analytical reports from a local mobile database.

### 1.2 Scope

The application supports the following operational areas:

- Dashboard overview with live business metrics
- Inventory management with full CRUD operations
- Sales transaction recording with real-time stock updates
- Reports for sales totals, profit estimates, and inventory valuation
- Low-stock monitoring with Android notifications
- User preferences for currency symbol and low-stock threshold
- CSV export for report data

### 1.3 Objectives

The main objectives of the project are:

- Demonstrate advanced Android development using Java and Material Design components
- Implement structured local data management using SQLite
- Maintain consistent navigation and branding across the application
- Provide a professional user experience with validation, dialogs, progress indicators, and analytical reporting

### 1.4 Technology Stack

- **Programming Language:** Java 11
- **Platform:** Android
- **Build Tool:** Gradle Kotlin DSL
- **Minimum SDK:** 24
- **Target SDK:** 36
- **Compile SDK:** 36
- **UI Framework:** AndroidX + Material 3
- **Database:** SQLite via `SQLiteOpenHelper`
- **Core UI Components:** Fragments, RecyclerView, BottomNavigationView, MaterialCardView
- **Utilities:** SharedPreferences, NotificationCompat, CSV file export

---

## 2. Functional Requirements

### 2.1 Core Functional Requirements

The application must:

- Display a professional splash screen on launch
- Provide consistent bottom navigation between Dashboard, Inventory, Sales, and Reports
- Allow users to create, view, update, and delete products
- Store each product with ID, name, price, stock, and category
- Record sales transactions and reduce available stock automatically
- Allow editing and deletion of existing sale transactions
- Restore stock correctly when sales are edited or deleted
- Alert the user when stock reaches the configured low-stock threshold
- Show business metrics such as total products, total sales, inventory value, and low-stock count
- Generate daily and weekly sales reports
- Calculate sales totals, profit totals, profit margin, and inventory valuation
- Export report data to CSV
- Store simple user preferences locally

### 2.2 Input and Validation Requirements

The system validates user input before saving data:

- Product name is required
- Product price is required
- Product stock is required
- Sale quantity is required
- Report and sales dates must be selected
- Sale quantities cannot exceed available stock
- Sales cannot be recorded when no products exist in inventory

### 2.3 Non-Functional Requirements

- The interface must be easy to navigate and visually consistent
- Local operations should complete quickly without requiring internet access
- Critical actions must use confirmation dialogs
- The application should provide progress indicators during data refresh operations
- User preferences and exported files should persist across app sessions

---

## 3. System Architecture

### 3.1 Architectural Style

The project follows a lightweight layered Android architecture:

**Presentation Layer**
- `SplashActivity`
- `MainActivity`
- `DashboardFragment`
- `InventoryFragment`
- `SalesFragment`
- `ReportsFragment`
- RecyclerView adapters and XML layouts

**Data Layer**
- `DatabaseHelper`

**Model Layer**
- `Product`
- `Sale`
- `DashboardMetrics`
- `ReportMetrics`

**Utility Layer**
- `PreferenceManager`
- `CurrencyUtils`
- `NotificationHelper`
- `CsvExporter`

### 3.2 Navigation Design

The application uses a single host activity with fragment-based navigation:

- `MainActivity` hosts the fragment container
- `BottomNavigationView` switches between the four main modules
- `SplashActivity` acts as the launcher activity and transitions into `MainActivity`

This structure keeps navigation consistent and reduces duplication between screens.

### 3.3 Package Structure

```text
app/src/main/java/com/example/businessinventorymanagementsystem/
  MainActivity.java
  SplashActivity.java

  /data
    DatabaseHelper.java

  /model
    Product.java
    Sale.java
    DashboardMetrics.java
    ReportMetrics.java

  /ui/adapter
    ProductAdapter.java
    SaleAdapter.java

  /ui/fragment
    DashboardFragment.java
    InventoryFragment.java
    SalesFragment.java
    ReportsFragment.java

  /util
    PreferenceManager.java
    CurrencyUtils.java
    NotificationHelper.java
    CsvExporter.java
```

---

## 4. User Interface Design

### 4.1 Branding and Theming

The application uses a unified visual identity built around:

- A branded splash screen
- Custom color palette defined in `colors.xml`
- Material 3 theme configuration in `themes.xml`
- Shared card and panel backgrounds for visual consistency
- A professional dashboard header with branded gradient styling

### 4.2 Main Screens

**Dashboard**
- Displays total products
- Displays total sales value
- Displays inventory valuation
- Displays low-stock item count
- Shows a low-stock watchlist using a RecyclerView

**Inventory**
- Provides a product form for add and edit operations
- Uses `EditText` and `Spinner` for structured data entry
- Displays products in a RecyclerView with custom product cards
- Supports edit and delete actions

**Sales**
- Provides sales entry form using `Spinner`, `EditText`, and `DatePicker`
- Records transactions against existing products
- Lists recent sales in a RecyclerView
- Supports edit and delete actions with stock reconciliation

**Reports**
- Supports daily and weekly quick filters
- Supports custom date range selection
- Displays sales totals, profit totals, inventory value, transactions, and profit margin
- Uses progress indicators as lightweight data visualization
- Supports CSV export and user preference configuration

### 4.3 UX Enhancements

Professional interaction elements included in the app:

- Progress indicators while loading screen data
- Confirmation dialogs for delete and save-sensitive actions
- Toast feedback for success and failure cases
- Notification alerts for low stock
- Inline validation for required fields

---

## 5. Database Design

### 5.1 Database Overview

The app uses a local SQLite database named `inventory_management.db`. The database is created and managed through `DatabaseHelper`, which extends `SQLiteOpenHelper`.

The system contains two core tables:

- `products`
- `sales`

### 5.2 Database Schema

**Table 1: products**

```sql
id INTEGER PRIMARY KEY AUTOINCREMENT
name TEXT NOT NULL
price REAL NOT NULL
stock INTEGER NOT NULL
category TEXT NOT NULL
```

**Table 2: sales**

```sql
id INTEGER PRIMARY KEY AUTOINCREMENT
product_id INTEGER NOT NULL
product_name TEXT NOT NULL
quantity INTEGER NOT NULL
unit_price REAL NOT NULL
profit REAL NOT NULL
sale_date TEXT NOT NULL
FOREIGN KEY(product_id) REFERENCES products(id)
```

### 5.3 Entity Relationship Summary

- One product can be referenced by many sales records
- Each sale record belongs to one product
- Product stock is updated whenever sales are inserted, updated, or deleted

### 5.4 Seed Data

The database is preloaded with sample products on first run:

- Office Chair
- Barcode Scanner
- Paper Ream
- Coffee Beans

This makes the application immediately usable during demonstrations.

---

## 6. Key Features and Implementation

### 6.1 Inventory Management

Inventory management is implemented in `InventoryFragment` and `DatabaseHelper`.

Supported operations:

- Add product
- View all products
- Edit product
- Delete product

Implementation notes:

- Product records are stored in SQLite
- Category selection is handled using a `Spinner`
- Validation prevents blank submissions
- Low-stock notifications are triggered when stock falls at or below the configured threshold

### 6.2 Sales Transaction Processing

Sales processing is implemented in `SalesFragment` and `DatabaseHelper`.

Flow:

1. User selects a product from the spinner
2. User enters quantity
3. User selects or confirms sale date
4. User confirms the operation in a dialog
5. The sale is inserted into the database
6. Product stock is reduced automatically
7. If stock becomes low, a notification is shown

Edit and delete operations also maintain stock integrity:

- Editing a sale first restores the previous quantity to the original product
- The updated sale is then validated and applied
- Deleting a sale restores the sold quantity back to stock

### 6.3 Dashboard Analytics

The dashboard aggregates operational metrics directly from SQLite:

- Total product count
- Total low-stock items
- Current inventory value
- Total recorded sales value

These values are wrapped in the `DashboardMetrics` model and rendered in `DashboardFragment`.

### 6.4 Reporting and Data Visualization

Reporting is implemented in `ReportsFragment`.

Supported analytics:

- Daily sales report
- Weekly sales report
- Sales total for a selected date range
- Profit total for a selected date range
- Profit margin percentage
- Inventory valuation
- Transaction count

The report screen also includes two horizontal progress indicators used as simple visual summaries for:

- Sales performance against inventory value
- Profit margin percentage

### 6.5 Preferences Management

User preferences are stored using `SharedPreferences` through `PreferenceManager`.

Stored settings:

- Currency symbol
- Low-stock threshold

These values are used throughout the app when formatting totals and determining alert conditions.

### 6.6 CSV Export

CSV export is handled by `CsvExporter`.

The exported file includes:

- Date range label
- Sales total
- Profit total
- Inventory value
- Transaction count
- Detailed transaction lines

The file is written to the app’s external documents directory for later sharing or review.

### 6.7 Low Stock Notifications

Low-stock alerts are handled by `NotificationHelper`.

Implementation details:

- A notification channel is created for Android O and above
- Notification permission is requested on Android 13 and above
- Alerts are displayed when stock falls below or equals the configured threshold

---

## 7. Screen-to-Responsibility Mapping

### 7.1 SplashActivity

- Launches the application
- Displays branded introduction screen
- Transitions to `MainActivity`

### 7.2 MainActivity

- Hosts fragment container
- Configures bottom navigation
- Requests notification permission when required

### 7.3 DashboardFragment

- Loads dashboard metrics
- Displays low-stock watchlist
- Provides quick navigation to inventory management

### 7.4 InventoryFragment

- Manages product CRUD
- Validates product input fields
- Shows add/edit state using the same form

### 7.5 SalesFragment

- Records and updates sales
- Uses `DatePickerDialog` for date input
- Reconciles stock after transactional changes

### 7.6 ReportsFragment

- Handles date-range reporting
- Calculates business metrics
- Supports CSV export
- Allows users to update reporting preferences

---

## 8. Build and Deployment Notes

### 8.1 Build Configuration

The project uses Gradle with Kotlin DSL configuration in `app/build.gradle.kts`.

Important build settings:

- `minSdk = 24`
- `targetSdk = 36`
- `versionCode = 1`
- `versionName = "1.0"`

### 8.2 Java Requirements

Application source compatibility is set to Java 11.  
The Android Gradle Plugin used in the project requires a Java 17 runtime for building the project.

### 8.3 Build Verification

The project was verified using:

```bash
./gradlew assembleDebug
```

Successful build output confirms that the debug APK can be generated without compilation errors.

---

## 9. Strengths of the Current Implementation

The current version of the application demonstrates:

- Clean separation between UI, model, data, and utility responsibilities
- Full local CRUD functionality without backend dependency
- Real-time stock consistency during sales operations
- Professional Android UI patterns with branded screens
- Analytical reporting and export capability
- Practical mobile-first business workflow

---

## 10. Limitations and Future Improvements

Although the current system is complete for the assignment scope, future versions could improve the solution by adding:

- Room persistence library for stronger abstraction over SQLite
- Search and filter functionality in inventory and sales lists
- Authentication and user roles
- Supplier management
- Product images and barcode support
- Charts using a dedicated graph library
- Cloud sync and backup support
- PDF export in addition to CSV
- Automated unit and UI test coverage for business workflows

---

## 11. Conclusion

StockPilot Pro provides a complete Android-based business inventory management solution with professional navigation, branded presentation, structured SQLite storage, real-time stock handling, low-stock notifications, and actionable reporting features.

From a software engineering perspective, the project demonstrates practical Android development skills across UI design, local persistence, transaction handling, reporting logic, and maintainable code organization. It satisfies the core requirements of a modern inventory system while leaving a clear path for future enterprise-level enhancements.
