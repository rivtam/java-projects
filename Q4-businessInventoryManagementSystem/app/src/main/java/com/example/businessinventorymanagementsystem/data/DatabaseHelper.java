package com.example.businessinventorymanagementsystem.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.businessinventorymanagementsystem.model.DashboardMetrics;
import com.example.businessinventorymanagementsystem.model.Product;
import com.example.businessinventorymanagementsystem.model.ReportMetrics;
import com.example.businessinventorymanagementsystem.model.Sale;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "inventory_management.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_PRODUCTS = "products";
    public static final String TABLE_SALES = "sales";

    public DatabaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_PRODUCTS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "price REAL NOT NULL," +
                "stock INTEGER NOT NULL," +
                "category TEXT NOT NULL)");

        db.execSQL("CREATE TABLE " + TABLE_SALES + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "product_id INTEGER NOT NULL," +
                "product_name TEXT NOT NULL," +
                "quantity INTEGER NOT NULL," +
                "unit_price REAL NOT NULL," +
                "profit REAL NOT NULL," +
                "sale_date TEXT NOT NULL," +
                "FOREIGN KEY(product_id) REFERENCES " + TABLE_PRODUCTS + "(id))");

        seedProducts(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SALES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCTS);
        onCreate(db);
    }

    private void seedProducts(SQLiteDatabase db) {
        insertSeedProduct(db, "Office Chair", 149.99, 8, "Furniture");
        insertSeedProduct(db, "Barcode Scanner", 89.50, 3, "Electronics");
        insertSeedProduct(db, "Paper Ream", 7.99, 22, "Stationery");
        insertSeedProduct(db, "Coffee Beans", 18.75, 6, "Breakroom");
    }

    private void insertSeedProduct(SQLiteDatabase db, String name, double price, int stock, String category) {
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("price", price);
        values.put("stock", stock);
        values.put("category", category);
        db.insert(TABLE_PRODUCTS, null, values);
    }

    public long addProduct(String name, double price, int stock, String category) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("price", price);
        values.put("stock", stock);
        values.put("category", category);
        return db.insert(TABLE_PRODUCTS, null, values);
    }

    public int updateProduct(int id, String name, double price, int stock, String category) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("price", price);
        values.put("stock", stock);
        values.put("category", category);
        return db.update(TABLE_PRODUCTS, values, "id=?", new String[]{String.valueOf(id)});
    }

    public int deleteProduct(int id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete(TABLE_SALES, "product_id=?", new String[]{String.valueOf(id)});
        return db.delete(TABLE_PRODUCTS, "id=?", new String[]{String.valueOf(id)});
    }

    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        try (Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PRODUCTS + " ORDER BY name ASC", null)) {
            while (cursor.moveToNext()) {
                products.add(productFromCursor(cursor));
            }
        }
        return products;
    }

    public List<Product> getLowStockProducts(int threshold) {
        List<Product> products = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        try (Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_PRODUCTS + " WHERE stock <= ? ORDER BY stock ASC, name ASC",
                new String[]{String.valueOf(threshold)})) {
            while (cursor.moveToNext()) {
                products.add(productFromCursor(cursor));
            }
        }
        return products;
    }

    public Product getProductById(int id) {
        SQLiteDatabase db = getReadableDatabase();
        try (Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PRODUCTS + " WHERE id=?",
                new String[]{String.valueOf(id)})) {
            if (cursor.moveToFirst()) {
                return productFromCursor(cursor);
            }
        }
        return null;
    }

    public long addSale(int productId, int quantity, String saleDate) {
        SQLiteDatabase db = getWritableDatabase();
        Product product = getProductById(productId);
        if (product == null || quantity <= 0 || product.getStock() < quantity) {
            return -1;
        }

        ContentValues saleValues = new ContentValues();
        saleValues.put("product_id", product.getId());
        saleValues.put("product_name", product.getName());
        saleValues.put("quantity", quantity);
        saleValues.put("unit_price", product.getPrice());
        saleValues.put("profit", product.getPrice() * quantity * 0.25d);
        saleValues.put("sale_date", saleDate);

        long saleId = db.insert(TABLE_SALES, null, saleValues);
        if (saleId > 0) {
            updateProductStock(db, productId, product.getStock() - quantity);
        }
        return saleId;
    }

    public boolean updateSale(int saleId, int newProductId, int newQuantity, String saleDate) {
        SQLiteDatabase db = getWritableDatabase();
        Sale existingSale = getSaleById(saleId);
        if (existingSale == null || newQuantity <= 0) {
            return false;
        }

        Product oldProduct = getProductById(existingSale.getProductId());
        if (oldProduct != null) {
            updateProductStock(db, oldProduct.getId(), oldProduct.getStock() + existingSale.getQuantity());
        }

        Product newProduct = getProductById(newProductId);
        if (newProduct == null || newProduct.getStock() < newQuantity) {
            if (oldProduct != null) {
                updateProductStock(db, oldProduct.getId(), oldProduct.getStock());
            }
            return false;
        }

        ContentValues values = new ContentValues();
        values.put("product_id", newProduct.getId());
        values.put("product_name", newProduct.getName());
        values.put("quantity", newQuantity);
        values.put("unit_price", newProduct.getPrice());
        values.put("profit", newProduct.getPrice() * newQuantity * 0.25d);
        values.put("sale_date", saleDate);

        int rows = db.update(TABLE_SALES, values, "id=?", new String[]{String.valueOf(saleId)});
        if (rows > 0) {
            updateProductStock(db, newProductId, newProduct.getStock() - newQuantity);
            return true;
        }

        if (oldProduct != null) {
            updateProductStock(db, oldProduct.getId(), oldProduct.getStock());
        }
        return false;
    }

    public boolean deleteSale(int saleId) {
        SQLiteDatabase db = getWritableDatabase();
        Sale existingSale = getSaleById(saleId);
        if (existingSale == null) {
            return false;
        }
        Product product = getProductById(existingSale.getProductId());
        if (product != null) {
            updateProductStock(db, product.getId(), product.getStock() + existingSale.getQuantity());
        }
        return db.delete(TABLE_SALES, "id=?", new String[]{String.valueOf(saleId)}) > 0;
    }

    public Sale getSaleById(int saleId) {
        SQLiteDatabase db = getReadableDatabase();
        try (Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_SALES + " WHERE id=?",
                new String[]{String.valueOf(saleId)})) {
            if (cursor.moveToFirst()) {
                return saleFromCursor(cursor);
            }
        }
        return null;
    }

    public List<Sale> getAllSales() {
        List<Sale> sales = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        try (Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_SALES + " ORDER BY sale_date DESC, id DESC", null)) {
            while (cursor.moveToNext()) {
                sales.add(saleFromCursor(cursor));
            }
        }
        return sales;
    }

    public List<Sale> getSalesBetweenDates(String startDate, String endDate) {
        List<Sale> sales = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        try (Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_SALES + " WHERE sale_date BETWEEN ? AND ? ORDER BY sale_date DESC, id DESC",
                new String[]{startDate, endDate})) {
            while (cursor.moveToNext()) {
                sales.add(saleFromCursor(cursor));
            }
        }
        return sales;
    }

    public DashboardMetrics getDashboardMetrics(int lowStockThreshold) {
        SQLiteDatabase db = getReadableDatabase();
        int totalProducts = singleInt(db, "SELECT COUNT(*) FROM " + TABLE_PRODUCTS, null);
        int lowStockCount = singleInt(db, "SELECT COUNT(*) FROM " + TABLE_PRODUCTS + " WHERE stock <= ?",
                new String[]{String.valueOf(lowStockThreshold)});
        double inventoryValue = singleDouble(db, "SELECT COALESCE(SUM(price * stock), 0) FROM " + TABLE_PRODUCTS, null);
        double totalSales = singleDouble(db, "SELECT COALESCE(SUM(quantity * unit_price), 0) FROM " + TABLE_SALES, null);
        return new DashboardMetrics(totalProducts, lowStockCount, inventoryValue, totalSales);
    }

    public ReportMetrics getReportMetrics(String startDate, String endDate) {
        SQLiteDatabase db = getReadableDatabase();
        String[] args = new String[]{startDate, endDate};
        double salesTotal = singleDouble(db,
                "SELECT COALESCE(SUM(quantity * unit_price), 0) FROM " + TABLE_SALES + " WHERE sale_date BETWEEN ? AND ?",
                args);
        double profitTotal = singleDouble(db,
                "SELECT COALESCE(SUM(profit), 0) FROM " + TABLE_SALES + " WHERE sale_date BETWEEN ? AND ?",
                args);
        int transactions = singleInt(db,
                "SELECT COUNT(*) FROM " + TABLE_SALES + " WHERE sale_date BETWEEN ? AND ?",
                args);
        double inventoryValue = singleDouble(db,
                "SELECT COALESCE(SUM(price * stock), 0) FROM " + TABLE_PRODUCTS,
                null);
        return new ReportMetrics(salesTotal, profitTotal, inventoryValue, transactions);
    }

    private void updateProductStock(SQLiteDatabase db, int productId, int newStock) {
        ContentValues values = new ContentValues();
        values.put("stock", newStock);
        db.update(TABLE_PRODUCTS, values, "id=?", new String[]{String.valueOf(productId)});
    }

    private Product productFromCursor(Cursor cursor) {
        return new Product(
                cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                cursor.getString(cursor.getColumnIndexOrThrow("name")),
                cursor.getDouble(cursor.getColumnIndexOrThrow("price")),
                cursor.getInt(cursor.getColumnIndexOrThrow("stock")),
                cursor.getString(cursor.getColumnIndexOrThrow("category"))
        );
    }

    private Sale saleFromCursor(Cursor cursor) {
        return new Sale(
                cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                cursor.getInt(cursor.getColumnIndexOrThrow("product_id")),
                cursor.getString(cursor.getColumnIndexOrThrow("product_name")),
                cursor.getInt(cursor.getColumnIndexOrThrow("quantity")),
                cursor.getDouble(cursor.getColumnIndexOrThrow("unit_price")),
                cursor.getDouble(cursor.getColumnIndexOrThrow("profit")),
                cursor.getString(cursor.getColumnIndexOrThrow("sale_date"))
        );
    }

    private int singleInt(SQLiteDatabase db, String query, String[] args) {
        try (Cursor cursor = db.rawQuery(query, args)) {
            if (cursor.moveToFirst()) {
                return cursor.getInt(0);
            }
        }
        return 0;
    }

    private double singleDouble(SQLiteDatabase db, String query, String[] args) {
        try (Cursor cursor = db.rawQuery(query, args)) {
            if (cursor.moveToFirst()) {
                return cursor.getDouble(0);
            }
        }
        return 0;
    }
}
