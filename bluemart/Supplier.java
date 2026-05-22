package bluemart;

import java.io.Serializable;

public class Supplier implements Serializable {

private static final long serialVersionUID = 1L;

private String supplierId;
private String name;
private String contactNumber;
private String email;
private String productSupplied;
private String address;

public Supplier(String supplierId, String name, String contactNumber,
String email, String productSupplied, String address) {
this.supplierId = supplierId;
this.name = name;
this.contactNumber = contactNumber;
this.email = email;
this.productSupplied = productSupplied;
this.address = address;
}

public String getSupplierId() { return supplierId; }
public String getName() { return name; }
public String getContactNumber() { return contactNumber; }
public String getEmail() { return email; }
public String getProductSupplied() { return productSupplied; }
public String getAddress() { return address; }

public void setSupplierId(String supplierId) { this.supplierId = supplierId; }
public void setName(String name) { this.name = name; }
public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
public void setEmail(String email) { this.email = email; }
public void setProductSupplied(String productSupplied) { this.productSupplied = productSupplied; }
public void setAddress(String address) { this.address = address; }

@Override
public String toString() {
return supplierId + " | " + name;
}
}
