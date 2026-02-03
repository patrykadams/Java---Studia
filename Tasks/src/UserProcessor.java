import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
class User {
private String username;
private String email;
public User(String username, String email) {
this.username = username;
this.email = email;
}
public String getUsername() {
return username;
}
public void setUsername(String username) {
this.username = username;
}
public String getEmail() {
return email;
}
public void setEmail(String email) {
this.email = email;
}
}
class UserManager {
private List<User> users;
public UserManager() {
this.users = new ArrayList<>();
}
public void addUser(User user) {
users.add(user);
}
public void displayUsers() {
if (users.isEmpty()) {
System.out.println("Brak użytkowników.");
} else {
for (User user : users) {
System.out.println("Nazwa użytkownika: " + user.getUsername());
System.out.println("Adres e-mail: " + user.getEmail());
System.out.println();
}
}
}
public void saveToFile(String fileName) {
try {
FileWriter writer = new FileWriter(fileName);
for (User user : users) {
writer.write(user.getUsername() + "," + user.getEmail() + "\n");
}
writer.close();
System.out.println("Dane użytkowników zapisane do pliku.");
} catch (IOException e) {
System.out.println("Błąd zapisu do pliku: " + e.getMessage());
}
}
public void loadFromFile(String fileName) {
try {
FileReader reader = new FileReader(fileName);
BufferedReader bufferedReader = new BufferedReader(reader);
String line;
while ((line = bufferedReader.readLine()) != null) {
String[] parts = line.split(",");
if (parts.length == 2) {
String username = parts[0];
String email = parts[1];
User user = new User(username, email);
users.add(user);
}
}
bufferedReader.close();
System.out.println("Dane użytkowników wczytane z pliku.");
} catch (FileNotFoundException e) {
System.out.println("Plik nie został znaleziony: " + e.getMessage());
} catch (IOException e) {
System.out.println("Błąd odczytu pliku: " + e.getMessage());
}
}
}
public class UserProcessor {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
UserManager userManager = new UserManager();
while (true) {
System.out.println("1. Dodaj użytkownika");
System.out.println("2. Wyświetl użytkowników");
System.out.println("3. Zapisz dane do pliku");
System.out.println("4. Wczytaj dane z pliku");
System.out.println("5. Zakończ");
int choice = scanner.nextInt();
scanner.nextLine(); // Pobranie znaku nowej linii po wybraniu opcji
switch (choice) {
case 1:
System.out.println("Podaj nazwę użytkownika:");
String username = scanner.nextLine();
System.out.println("Podaj adres e-mail:");
String email = scanner.nextLine();
User user = new User(username, email);
userManager.addUser(user);
break;
case 2:
userManager.displayUsers();
break;
case 3:
System.out.println("Podaj nazwę pliku:");
String saveFileName = scanner.nextLine();
userManager.saveToFile(saveFileName);
break;
case 4:
System.out.println("Podaj nazwę pliku:");
String loadFileName = scanner.nextLine();
userManager.loadFromFile(loadFileName);
break;
case 5:
System.out.println("Program zakończony.");
return;
default:
System.out.println("Nieprawidłowy wybór. Wybierz ponownie.");
break;
}
}
}
}