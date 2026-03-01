package filter_Api;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Abstract class for Orders
abstract class Order {
    public abstract String getName();
    public abstract double getCost();
    public abstract String prepare();
}

// Pizza class
class Pizza extends Order {


    @Override
    public String getName() {
        return "";
    }

    @Override
    public double getCost() {
        return 15.0;
    }

    @Override
    public String prepare() {
        return "Prepare for food: Pizza";
    }
}

// Briyani class
class Briyani extends Order {
    @Override
    public String getName() {
        return "Briyani";
    }

    @Override
    public double getCost() {
        return 5.0;
    }

    @Override
    public String prepare() {
        return "Prepare for food: Briyani";
    }
}

// Main class
public class Filter_Functions {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        List<Order> orders = new ArrayList<>();

        System.out.println("Enter your orders (type 'done' to finish):");

        while (true) {
            System.out.print("Order: ");
            String input = scan.nextLine();

            if (input.equalsIgnoreCase("done")) {
                break;
            }

            switch (input.toLowerCase()) {
                case "pizza":
                    orders.add(new Pizza());
                    break;
                case "briyani":
                    orders.add(new Briyani());
                    break;
                default:
                    System.out.println("Not a valid order!");
            }
        }

        double totalCost = 0;
        System.out.println("\nYour Orders:");
        for (Order order : orders) {
            System.out.println(order.prepare() + " | Cost: $" + order.getCost());
            totalCost += order.getCost();
        }

        System.out.println("\nTotal Cost: $" + totalCost);

    }
}
