package bluemart;

import java.io.*;
import java.util.ArrayList;

public class SupplierManager {

private static SupplierManager instance;

public static SupplierManager getInstance() {
if (instance == null) {
instance = new SupplierManager();
}
return instance;
}

private ArrayList<Supplier> suppliers;
private static final String FILE_PATH = "suppliers.dat";

private SupplierManager() {
suppliers = new ArrayList<Supplier>();
loadFromFile();
if (suppliers.isEmpty()) {
loadSampleData();
}
}

public ArrayList<Supplier> getAllSuppliers() {
return suppliers;
}

public void addSupplier(Supplier supplier) {
suppliers.add(supplier);
saveToFile();
}

public boolean updateSupplier(Supplier updated) {
for (int i = 0; i < suppliers.size(); i++) {
if (suppliers.get(i).getSupplierId().equalsIgnoreCase(updated.getSupplierId())) {
suppliers.set(i, updated);
saveToFile();
return true;
}
}
return false;
}

public boolean deleteSupplier(String supplierId) {
for (int i = 0; i < suppliers.size(); i++) {
if (suppliers.get(i).getSupplierId().equalsIgnoreCase(supplierId)) {
suppliers.remove(i);
saveToFile();
return true;
}
}
return false;
}

public Supplier findById(String supplierId) {
for (Supplier s : suppliers) {
if (s.getSupplierId().equalsIgnoreCase(supplierId)) {
return s;
}
}
return null;
}

public boolean idExists(String supplierId) {
return findById(supplierId) != null;
}


public ArrayList<Supplier> search(String keyword) {
ArrayList<Supplier> results = new ArrayList<Supplier>();
if (keyword == null || keyword.trim().isEmpty()) {
return suppliers;
}
String kw = keyword.toLowerCase().trim();
for (Supplier s : suppliers) {
if (s.getSupplierId().toLowerCase().contains(kw)
|| s.getName().toLowerCase().contains(kw)
|| s.getProductSupplied().toLowerCase().contains(kw)) {
results.add(s);
}
}
return results;
}

@SuppressWarnings("unchecked")
private void saveToFile() {
try {
ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH));
oos.writeObject(suppliers);
oos.close();
} catch (IOException e) {
System.err.println("Error saving suppliers: " + e.getMessage());
}
}

@SuppressWarnings("unchecked")
private void loadFromFile() {
File file = new File(FILE_PATH);
if (!file.exists()) return;
try {
ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
suppliers = (ArrayList<Supplier>) ois.readObject();
ois.close();
} catch (Exception e) {
System.err.println("Error loading suppliers: " + e.getMessage());
suppliers = new ArrayList<Supplier>();
}
}

private void loadSampleData() {
suppliers.add(new Supplier("SUP001", "Sunshine Foods", "09171234567", "sunshine@foods.ph", "Rice, Grains", "123 Espana Blvd, Manila"));
suppliers.add(new Supplier("SUP002", "Golden Foods Inc.", "09182345678", "golden@foodsinc.com", "Cooking Oil, Fats", "456 Quezon Ave, QC"));
suppliers.add(new Supplier("SUP003", "Nissin PH", "09193456789", "nissin@ph.com", "Instant Noodles", "789 EDSA, Mandaluyong"));
suppliers.add(new Supplier("SUP004", "Century Pacific", "09204567890", "century@pacific.ph", "Canned Goods", "321 Roxas Blvd, Pasay"));
suppliers.add(new Supplier("SUP005", "Unilever PH", "09215678901", "unilever@ph.com", "Personal Care", "654 Ayala Ave, Makati"));
saveToFile();
}
}
