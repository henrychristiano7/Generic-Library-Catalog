import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            GenericCatalog<LibraryItem> catalog = new GenericCatalog<>();

            while (true) {
                System.out.println("\nMenu:");
                System.out.println("1. Add a new library item");
                System.out.println("2. Remove an item");
                System.out.println("3. View the current catalog");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();  // Consume newline

                switch (choice) {
                    case 1:
                        System.out.print("Enter title: ");
                        String title = scanner.nextLine();
                        System.out.print("Enter author: ");
                        String author = scanner.nextLine();
                        System.out.print("Enter item ID: ");
                        int itemID = scanner.nextInt();
                        catalog.addItem(new LibraryItem(title, author, itemID));
                        System.out.println("Item added successfully!");
                        break;
                    case 2:
                        System.out.print("Enter item ID to remove: ");
                        int removeID = scanner.nextInt();
                        boolean removed = false;
                        for (LibraryItem item : catalog.getCatalog()) {
                            if (item.getItemID() == removeID) {
                                catalog.removeItem(item);
                                System.out.println("Item removed successfully!");
                                removed = true;
                                break;
                            }
                        }
                        if (!removed) {
                            System.out.println("Item not found!");
                        }
                        break;
                    case 3:
                        System.out.println("Current catalog:");
                        catalog.displayCatalog();
                        break;
                    case 4:
                        System.out.println("Exiting...");
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice! Please enter a valid option.");
                }
            }
        }
    }
}
