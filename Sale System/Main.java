import java.util.*;

public class Main {
    public static void main(String[] args) {
        //welcome code for the user to let them know what the system is.
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Greggs sale system!");
        System.out.println("Please select an option");
        System.out.print("1. View stock levels\n2. Add stock\n3. Remove stock\n4. Place an order\n5. Exit\n");
        int choice = scanner.nextInt();

        switch(choice) {
            //allows user to view stock levels, add stock, remove stock, place an order or exit the system.
            case 1:
                StockLevel stockLevel = new StockLevel();
                stockLevel.quantity();
                break;
            case 2:
                StockLevel addStock = new StockLevel();
                addStock.addStock();
                break;
            case 3:
                StockLevel removeStock = new StockLevel();
                removeStock.removeStock();
                break;
            case 4:
                StockLevel placeOrder = new StockLevel();
                placeOrder.itemPrice();
                break;
            case 5:
                System.out.println("Exiting the system. Goodbye!");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
        scanner.close();
    }
}
