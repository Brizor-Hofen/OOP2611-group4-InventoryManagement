import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InventoryItem[] items = new InventoryItem[3];
        items[0] = new InventoryItem();
        items[0].setItemName("Sample A");
        items[0].setMaxStockCapacity(80);
        items[1] = new InventoryItem("Sample B", 40, 100);
        items[2] = new InventoryItem("Sample C", 40, 100);
        displayItems(items);

        // Step 10: repeat the menu until the user chooses 0.
        int choice;
        do {
            System.out.println("\n1. Display all objects");
            System.out.println("2. Restock");
            System.out.println("3. Sell");
            System.out.println("4. Check stockQuantity");
            System.out.println("5. Change maxStockCapacity");
            System.out.println("0. Exit");
            choice = readInt(scanner, "Choose an option: ");

            if (choice == 1) {
                displayItems(items);
            } else if (choice >= 2 && choice <= 5) {
                // Step 11: find the item by its ID.
                int id = readInt(scanner, "Enter item ID: ");
                InventoryItem selected = null;
                for (InventoryItem item : items) {
                    if (item.getItemId() == id) {
                        selected = item;
                        break;
                    }
                }

                if (selected == null) {
                    System.out.println("Object not found.");
                } else if (choice == 2 || choice == 3) {
                    int amount = readInt(scanner, "Enter amount: ");
                    boolean accepted;
                    if (choice == 2) {
                        accepted = selected.restock(amount);
                    } else {
                        accepted = selected.sell(amount);
                    }

                    if (accepted) {
                        System.out.println("Accepted.");
                    } else {
                        System.out.println("Rejected.");
                    }
                    System.out.println("Stock quantity: " + selected.getStockQuantity());
                } else if (choice == 4) {
                    System.out.println("Stock quantity: " + selected.getStockQuantity());
                } else if (choice == 5) {
                    int limit = readInt(scanner, "Enter new limit: ");
                    selected.setMaxStockCapacity(limit);
                    if (selected.getMaxStockCapacity() == limit) {
                        System.out.println("Limit accepted.");
                    } else {
                        System.out.println("Limit rejected.");
                    }
                    System.out.println("Max capacity: " + selected.getMaxStockCapacity());
                }
            } else if (choice != 0) {
                System.out.println("Invalid option. Choose 0 to 5.");
            }
        } while (choice != 0);
    }

    private static void displayItems(InventoryItem[] items) {
        for (InventoryItem item : items) {
            System.out.println(item);
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            if (!scanner.hasNext()) {
                return 0;
            }
            scanner.next();
            System.out.print("Invalid input. Enter a whole number: ");
        }
        return scanner.nextInt();
    }
}
