package bluemart;

import java.io.Serializable;

public class Product implements Serializable {

private static final long serialVersionUID = 1L;

private String productId;
private String name;
private String category;
private int quantity;
private double price;
private String supplier;
private String expiryDate;

public Product(String productId, String name, String category,
int quantity, double price,
String supplier, String expiryDate) {
this.productId = productId;
this.name = name;
this.category = category;
this.quantity = quantity;
this.price = price;
this.supplier = supplier;
this.expiryDate = expiryDate;
}

public String getProductId() { return productId; }
public String getName() { return name; }
public String getCategory() { return category; }
public int getQuantity() { return quantity; }
public double getPrice() { return price; }
public String getSupplier() { return supplier; }
public String getExpiryDate() { return expiryDate; }

public void setProductId(String productId) { this.productId = productId; }
public void setName(String name) { this.name = name; }
public void setCategory(String category) { this.category = category; }
public void setQuantity(int quantity) { this.quantity = quantity; }
public void setPrice(double price) { this.price = price; }
public void setSupplier(String supplier) { this.supplier = supplier; }
public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }


public boolean isLowStock() {
return quantity < 10;
}


@Override
public String toString() {
return productId + " | " + name;
}
}
