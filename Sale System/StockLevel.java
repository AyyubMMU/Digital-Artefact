import java.util.*;

public class StockLevel{
    //declare the variables for the stock price, name and quantity.
    private double[] _price;
    private String[] _name;
    private int[] _quantity;

    public StockLevel(){
        //use the variables from above and assign them to the items in stock.
        _name = new String[] {"Sausage Roll", "Sandwiches", "Sweet stuff", "Cheese pastie"};
        _price = new double[] {1.50, 2.50, 1.00, 1.85};
        _quantity = new int[] {0, 0, 0, 0};
    }
    
    public void addStock(){
        //allows user to add a new item to the stock list and displays the updated stock list.
        ArrayList<String> stock = new ArrayList<String>();

        stock.add("Sausage Roll");
        stock.add("Sandwiches");
        stock.add("Sweet stuff");
        stock.add("Cheese pastie");

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter an item to add to the stock:");
        String newItem = scanner.nextLine();
        stock.add(newItem);
        scanner.close();

        System.out.println("The following items are now in stock:");
        for (String item : stock) {
            System.out.println(item);
        }
    }

    public void quantity() {
        //allows the user to input the quantity of each item in stock and displays the current stock levels.
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < _name.length; i++) {
            System.out.println("How many " + _name[i] + " are in stock?");
            _quantity[i] = scanner.nextInt();
            if (_quantity[i] < 0) {
                System.out.println("Quantity cannot be negative. Please enter a valid quantity.");
                i--;
            }
            if (_quantity[i] > 1000) {
                System.out.println("Quantity cannot exceed 1000. Please enter a valid quantity.");
                i--;
            }
        }

        System.out.println("Current stock levels:");
        for (int i = 0; i < _name.length; i++) {
            System.out.println(_name[i] + " - £" + _price[i] + " - quantity: " + _quantity[i]);
        }
    }

    public void itemPrice() {
        //allows the user to select an item from the stock list and displays the price of the selected item.
        for (int i = 0; i < _name.length; i++) {
            System.out.println((i + 1) + ". " + _name[i] + " price: £" + _price[i]);
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Select an item to add to order: ");
        int itemChoice = scanner.nextInt();

        switch (itemChoice) {
            case 1:
                System.out.println("You have selected a sausage roll. The price is £" + _price[0]);
                sausageRollChoice();
                break;
            case 2:
                System.out.println("You have selected a sandwich. The price is £" + _price[1]);
                sandwichChoice();
                break;
            case 3:
                System.out.println("You have selected sweet stuff. The price is £" + _price[2]);
                sweetChoice();
                break;
            case 4:
                System.out.println("You have selected a cheese pastie. The price is £" + _price[3]);
                cheesePastieChoice();
                break;
            default:
                System.out.println("Invalid selection.");
        }
        scanner.close();
    }

    public void sausageRollChoice() {
        //allows the user to input the quantity of sausage rolls they would like and displays the total price for the order.
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many sausage rolls would you like to order?");
        int sausageRollOrder = scanner.nextInt();
        double totalPrice = sausageRollOrder * _price[0];
        System.out.println("The total price for " + sausageRollOrder + " sausage rolls is £" + totalPrice);

        System.out.println("Would you like to add another item to your order? (yes/no)");
        String addAnotherItem = scanner.next();

        if (addAnotherItem.equalsIgnoreCase("yes")) {
            itemPrice();
        } else {
            System.out.println("Thank you for your order! Your total is £" + totalPrice);
        }
        scanner.close();
    }

    public void sandwichChoice() {
        //allows the user to input the quantity of sandwiches they would like and displays the total price for the order.
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many sandwiches would you like to order?");
        int sandwichOrder = scanner.nextInt();
        double totalPrice = sandwichOrder * _price[1];
        System.out.println("The total price for " + sandwichOrder + " sandwiches is £" + totalPrice);

        System.out.println("Would you like to add another item to your order? (yes/no)");
        String addAnotherItem = scanner.next();

        if (addAnotherItem.equalsIgnoreCase("yes")) {
            itemPrice();
        } else {
            System.out.println("Thank you for your order!");
        }
        scanner.close();
    }

    public void sweetChoice() {
        //allows the user to input the quantity of sweet stuff they would like and displays the total price for the order.
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many units of sweet stuff would you like to order?");
        int sweetOrder = scanner.nextInt();
        double totalPrice = sweetOrder * _price[2];
        System.out.println("The total price for " + sweetOrder + " units of sweet stuff is £" + totalPrice);

        System.out.println("Would you like to add another item to your order? (yes/no)");
        String addAnotherItem = scanner.next();

        if (addAnotherItem.equalsIgnoreCase("yes")) {
            itemPrice();
        } else {
            System.out.println("Thank you for your order!");
        }
        scanner.close();
    }

    public void cheesePastieChoice() {
        //allows the user to input the quantity of cheese pasties they would like and displays the total price for the order.
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many cheese pasties would you like to order?");
        int cheesePastieOrder = scanner.nextInt();
        double totalPrice = cheesePastieOrder * _price[3];
        System.out.println("The total price for " + cheesePastieOrder + " cheese pasties is £" + totalPrice);

        System.out.println("Would you like to add another item to your order? (yes/no)");
        String addAnotherItem = scanner.next();

        if (addAnotherItem.equalsIgnoreCase("yes")) {
            itemPrice();
        } else {
            System.out.println("Thank you for your order!");
        }
        scanner.close();
    }

    public void removeStock() {
        //allows the user to select an item from the stock list and removes it from the stock list.
        Scanner scanner = new Scanner(System.in);
        System.out.println("Select an item to remove from stock: ");
        System.out.print("1. Sausage Roll\n2. Sandwiches\n3. Sweet stuff\n4. Cheese pastie\n");
        int itemChoice = scanner.nextInt();

        switch (itemChoice) {
            case 1:
                System.out.println("You have selected to remove sausage rolls from stock.");
                break;
            case 2:
                System.out.println("You have selected to remove sandwiches from stock.");
                break;
            case 3:
                System.out.println("You have selected to remove sweet stuff from stock.");
                break;
            case 4:
                System.out.println("You have selected to remove cheese pasties from stock.");
                break;
            default:
                System.out.println("Invalid selection.");
        }
        scanner.close();
    }
}