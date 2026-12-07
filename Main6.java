import java.util.ArrayList;

class MenuItem {
    String name;
    double price;

    MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Customer {
    String name;

    Customer(String name) {
        this.name = name;
    }
}

class Order {
    Customer customer;
    ArrayList<MenuItem> items = new ArrayList<>();

    Order(Customer customer) {
        this.customer = customer;
    }

    void addItem(MenuItem item) {
        items.add(item);
        System.out.println(item.name + " added");
    }

    void calculateBill() {
        double total = 0;

        for (MenuItem item : items) {
            total += item.price;
        }

        double discount = 0;

        if (total >= 1000) {
            discount = total * 0.10;
        } else if (total >= 500) {
            discount = total * 0.05;
        }

        System.out.println("Customer: " + customer.name);
        System.out.println("Subtotal: " + total);
        System.out.println("Discount: " + discount);
        System.out.println("Final Bill: " + (total - discount));
    }
}

class Restaurant {
    ArrayList<MenuItem> menu = new ArrayList<>();

    void addMenuItem(MenuItem item) {
        menu.add(item);
    }

    void displayMenu() {
        for (MenuItem item : menu) {
            System.out.println(item.name + " - Rs." + item.price);
        }
    }
}

public class Main6 {
    public static void main(String[] args) {
        Restaurant r = new Restaurant();

        MenuItem m1 = new MenuItem("Pizza", 500);
        MenuItem m2 = new MenuItem("Burger", 250);
        MenuItem m3 = new MenuItem("Juice", 150);

        r.addMenuItem(m1);
        r.addMenuItem(m2);
        r.addMenuItem(m3);

        System.out.println("Restaurant Menu:");
        r.displayMenu();

        Customer c = new Customer("Priya");
        Order order = new Order(c);

        order.addItem(m1);
        order.addItem(m2);
        order.addItem(m3);

        System.out.println("\nOrder Bill:");
        order.calculateBill();
    }
}
