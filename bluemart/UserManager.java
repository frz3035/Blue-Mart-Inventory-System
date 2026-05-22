package bluemart;

import java.io.*;
import java.util.ArrayList;

public class UserManager {

private static UserManager instance;

public static UserManager getInstance() {
if (instance == null) {
instance = new UserManager();
}
return instance;
}

private ArrayList<Employee> employees;
private Employee currentUser;
private static final String FILE_PATH = "employees.dat";

private UserManager() {
employees = new ArrayList<Employee>();
currentUser = null;
loadFromFile();
if (employees.isEmpty()) {

employees.add(new Employee("admin", "admin123", "Admin User"));
saveToFile();
}
}

public Employee login(String username, String password) {
for (Employee e : employees) {
if (e.getUsername().equalsIgnoreCase(username)
&& e.getPassword().equals(password)) {
currentUser = e;
return e;
}
}
return null;
}


public void logout() {
currentUser = null;
}


public Employee getCurrentUser() {
return currentUser;
}

public boolean register(String username, String password, String displayName) {
if (usernameExists(username)) {
return false;
}
employees.add(new Employee(username, password, displayName));
saveToFile();
return true;
}


public boolean usernameExists(String username) {
for (Employee e : employees) {
if (e.getUsername().equalsIgnoreCase(username)) {
return true;
}
}
return false;
}


public void updateDisplayName(String newDisplayName) {
if (currentUser != null) {
currentUser.setDisplayName(newDisplayName);
saveToFile();
}
}

public boolean changePassword(String oldPassword, String newPassword) {
if (currentUser == null) return false;
if (!currentUser.getPassword().equals(oldPassword)) {
return false;
}
currentUser.setPassword(newPassword);
saveToFile();
return true;
}

@SuppressWarnings("unchecked")
private void saveToFile() {
try {
ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH));
oos.writeObject(employees);
oos.close();
} catch (IOException e) {
System.err.println("Error saving employees: " + e.getMessage());
}
}

@SuppressWarnings("unchecked")
private void loadFromFile() {
File file = new File(FILE_PATH);
if (!file.exists()) return;
try {
ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
employees = (ArrayList<Employee>) ois.readObject();
ois.close();
} catch (Exception e) {
System.err.println("Error loading employees: " + e.getMessage());
employees = new ArrayList<Employee>();
}
}
}
