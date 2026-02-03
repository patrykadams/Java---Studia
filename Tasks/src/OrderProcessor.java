import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Item {
    private String name;
    private double price;

    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

class Order {
    private List<Item> items;

    public Order() {
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public void displayItems() {
        if (items.isEmpty()) {
            System.out.println("Brak przedmiotów w zamówieniu.");
        } else {
            for (Item item : items) {
                System.out.println("Przedmiot: " + item.getName());
                System.out.println("Cena: " + item.getPrice());
                System.out.println();
            }
        }
    }

    public double calculateTotalPrice() {
        double totalPrice = 0.0;
        for (Item item : items) {
            totalPrice += item.getPrice();
        }
        return totalPrice;
    }
}

class OrderManager {
    private List<Order> orders;

    public OrderManager() {
        this.orders = new ArrayList<>();
    }

    public void createOrder() {
        Order order = new Order();
        orders.add(order);
        System.out.println("Utworzono nowe zamówienie.");
    }

    public void displayOrders() {
        if (orders.isEmpty()) {
            System.out.println("Brak zamówień.");
        } else {
            for (int i = 0; i < orders.size(); i++) {
                System.out.println("Zamówienie " + (i + 1));
                orders.get(i).displayItems();
            }
        }
    }

    public void addItemToOrder(int orderIndex, Item item) {
        if (orderIndex >= 0 && orderIndex < orders.size()) {
            orders.get(orderIndex).addItem(item);
            System.out.println("Przedmiot dodany do zamówienia.");
        } else {
            System.out.println("Nieprawidłowy indeks zamówienia.");
        }
    }

    public void removeItemFromOrder(int orderIndex, Item item) {
        if (orderIndex >= 0 && orderIndex < orders.size()) {
            orders.get(orderIndex).removeItem(item);
            System.out.println("Przedmiot usunięty z zamówienia.");
        } else {
            System.out.println("Nieprawidłowy indeks zamówienia.");
        }
    }

    public double calculateTotalPrice(int orderIndex) {
        if (orderIndex >= 0 && orderIndex < orders.size()) {
            return orders.get(orderIndex).calculateTotalPrice();
        } else {
            System.out.println("Nieprawidłowy indeks zamówienia.");
            return 0.0;
        }
    }
}

public class OrderProcessor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OrderManager orderManager = new OrderManager();
        while (true) {
            System.out.println("1. Utwórz zamówienie");
            System.out.println("2. Wyświetl zamówienia");
            System.out.println("3. Dodaj przedmiot do zamówienia");
            System.out.println("4. Usuń przedmiot z zamówienia");
            System.out.println("5. Oblicz całkowitą cenę zamówienia");
            System.out.println("6. Zakończ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    orderManager.createOrder();
                    break;
                case 2:
                    orderManager.displayOrders();
                    break;
                case 3:
                    System.out.println("Podaj indeks zamówienia:");
                    int addIndex = scanner.nextInt();
                    scanner.nextLine(); 
                    System.out.println("Podaj nazwę przedmiotu:");
                    String addItemName = scanner.nextLine();
                    System.out.println("Podaj cenę przedmiotu:");
                    double addItemPrice = scanner.nextDouble();
                    Item addItem = new Item(addItemName, addItemPrice);
                    orderManager.addItemToOrder(addIndex - 1, addItem);
                    break;
                case 4:
                    System.out.println("Podaj indeks zamówienia:");
                    int removeIndex = scanner.nextInt();
                    scanner.nextLine(); 
                    System.out.println("Podaj nazwę przedmiotu:");
                    String removeItemName = scanner.nextLine();
                    Item removeItem = new Item(removeItemName, 0.0);
                    orderManager.removeItemFromOrder(removeIndex - 1, removeItem);
                    break;
                case 5:
                    System.out.println(
                        
                        
                        "Podaj indeks zamówienia:");
                    int priceIndex = scanner.nextInt();
                    scanner.nextLine(); 
                    double totalPrice = orderManager.calculateTotalPrice(priceIndex - 1);
                    System.out.println("Całkowita cena zamówienia: " + totalPrice);
                    break;
                case 6:
                    System.out.println("Program zakończony.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Nieprawidłowy wybór. Wybierz ponownie.");
                    break;
            }
        }
    }
}