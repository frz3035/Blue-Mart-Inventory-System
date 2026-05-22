package bluemart;

import java.io.*;
import java.util.ArrayList;

public class InventoryManager {

private static InventoryManager instance;

public static InventoryManager getInstance() {
if (instance == null) {
instance = new InventoryManager();
}
return instance;
}

private ArrayList<Product> products;
private static final String FILE_PATH = "products.dat";

private InventoryManager() {
products = new ArrayList<Product>();
loadFromFile();
if (products.isEmpty()) {
loadSampleData();
}
}


public ArrayList<Product> getAllProducts() {
return products;
}


public void addProduct(Product product) {
products.add(product);
saveToFile();
}


public boolean updateProduct(Product updated) {
for (int i = 0; i < products.size(); i++) {
if (products.get(i).getProductId().equalsIgnoreCase(updated.getProductId())) {
products.set(i, updated);
saveToFile();
return true;
}
}
return false;
}


public boolean deleteProduct(String productId) {
for (int i = 0; i < products.size(); i++) {
if (products.get(i).getProductId().equalsIgnoreCase(productId)) {
products.remove(i);
saveToFile();
return true;
}
}
return false;
}


public Product findById(String productId) {
for (Product p : products) {
if (p.getProductId().equalsIgnoreCase(productId)) {
return p;
}
}
return null;
}


public boolean idExists(String productId) {
return findById(productId) != null;
}

public ArrayList<Product> search(String keyword) {
ArrayList<Product> results = new ArrayList<Product>();
if (keyword == null || keyword.trim().isEmpty()) {
return products;
}
String kw = keyword.toLowerCase().trim();
for (Product p : products) {
if (p.getProductId().toLowerCase().contains(kw)
|| p.getName().toLowerCase().contains(kw)
|| p.getCategory().toLowerCase().contains(kw)) {
results.add(p);
}
}
return results;
}


public ArrayList<Product> getLowStockProducts() {
ArrayList<Product> low = new ArrayList<Product>();
for (Product p : products) {
if (p.isLowStock()) {
low.add(p);
}
}
return low;
}


public void reduceQuantity(String productId, int amount) {
Product p = findById(productId);
if (p != null) {
int newQty = p.getQuantity() - amount;
if (newQty < 0) newQty = 0;
p.setQuantity(newQty);
saveToFile();
}
}


public int getCategoryCount() {
ArrayList<String> cats = new ArrayList<String>();
for (Product p : products) {
if (!cats.contains(p.getCategory())) {
cats.add(p.getCategory());
}
}
return cats.size();
}

@SuppressWarnings("unchecked")
private void saveToFile() {
try {
ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH));
oos.writeObject(products);
oos.close();
} catch (IOException e) {
System.err.println("Error saving products: " + e.getMessage());
}
}

@SuppressWarnings("unchecked")
private void loadFromFile() {
File file = new File(FILE_PATH);
if (!file.exists()) return;
try {
ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
products = (ArrayList<Product>) ois.readObject();
ois.close();
} catch (Exception e) {
System.err.println("Error loading products: " + e.getMessage());
products = new ArrayList<Product>();
}
}

private void loadSampleData() {
products.add(new Product("PRD001", "White Rice 5kg", "Grains", 50, 250.00, "Sunshine Foods", "2026-12-01"));
products.add(new Product("PRD002", "Cooking Oil 1L", "Condiments", 30, 85.00, "Golden Foods Inc.", "2026-08-15"));
products.add(new Product("PRD003", "Instant Noodles", "Instant Food", 8, 12.00, "Nissin PH", "2026-06-30"));
products.add(new Product("PRD004", "Canned Sardines", "Canned Goods", 45, 22.00, "Century Pacific", "2027-01-01"));
products.add(new Product("PRD005", "Fresh Eggs (tray)","Dairy & Eggs", 5, 175.00, "Local Farm Co.", "2025-05-30"));
products.add(new Product("PRD006", "Laundry Detergent","Household", 20, 68.00, "Procter & Gamble", "2027-05-01"));
products.add(new Product("PRD007", "Shampoo 200ml", "Personal Care", 3, 89.00, "Unilever PH", "2027-03-10"));
products.add(new Product("PRD008", "Bottled Water 1.5L","Beverages", 60, 18.00, "Absolute Water", "2026-09-01"));
saveToFile();
}
}
