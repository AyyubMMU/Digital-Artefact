import java.util.*;

public class StockLevel{
    private double[] _price;
    private String[] _name;
    private int[] _quantity;

    public StockLevel(){
        double[] price = _price;
        String[] name = _name;
        int[] quantity = _quantity;
    }
    
    public void addStock(){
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
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many sausage rolls are in stock?");
        int sausageRolls = scanner.nextInt();
        System.out.println("How many sandwiches are in stock?");
        int sandwiches = scanner.nextInt();
        System.out.println("How much sweet stuff is in stock?");
        int sweet = scanner.nextInt();
        System.out.println("How many cheese pasties are in stock?");
        int cheesePastie = scanner.nextInt();
        scanner.close();
        
        ArrayList<Integer> itemQuantity = new ArrayList<Integer>();
        itemQuantity.add(sausageRolls);
        itemQuantity.add(sandwiches);
        itemQuantity.add(sweet);
        itemQuantity.add(cheesePastie);

        for (int i = 0; i < itemQuantity.size(); i++) {
            System.out.println("Item " + (i + 1) + " quantity: " + itemQuantity.get(i));
        }
    }

    public void itemPrice() {
        StockLevel price = new StockLevel();

        double sausageRollPrice = 1.50;
        double sandwichPrice = 2.50;
        double sweetPrice = 1.00;
        double cheesePastiePrice = 1.85;

        for (int i = 0; i < 4; i++) {
            System.out.println("Item " + (i + 1) + " price: £" + (i == 0 ? sausageRollPrice : i == 1 ? sandwichPrice : i == 2 ? sweetPrice : cheesePastiePrice));
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Select an item to add to order: ");
        int itemChoice = scanner.nextInt();

        switch (itemChoice) {
            case 1:
                System.out.println("You have selected a sausage roll. The price is £" + sausageRollPrice);
                sausageRollChoice();
                break;
            case 2:
                System.out.println("You have selected a sandwich. The price is £" + sandwichPrice);
                sandwichChoice();
                break;
            case 3:
                System.out.println("You have selected sweet stuff. The price is £" + sweetPrice);
                sweetChoice();
                break;
            case 4:
                System.out.println("You have selected a cheese pastie. The price is £" + cheesePastiePrice);
                cheesePastieChoice();
                break;
            default:
                System.out.println("Invalid selection.");
        }
        scanner.close();
    }

    public void sausageRollChoice() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many sausage rolls would you like to order?");
        int sausageRollOrder = scanner.nextInt();
        double sausageRollPrice = 1.50;
        double totalPrice = sausageRollOrder * sausageRollPrice;
        System.out.println("The total price for " + sausageRollOrder + " sausage rolls is £" + totalPrice);

        System.out.println("Would you like to add another item to your order? (yes/no)");
        String addAnotherItem = scanner.next();

        if (addAnotherItem.equalsIgnoreCase("yes")) {
            itemPrice();
        } else {
            System.out.println("Thank you for your order!");
        }
        scanner.close();
    }

    public void sandwichChoice() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many sandwiches would you like to order?");
        int sandwichOrder = scanner.nextInt();
        double sandwichPrice = 2.50;
        double totalPrice = sandwichOrder * sandwichPrice;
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
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many units of sweet stuff would you like to order?");
        int sweetOrder = scanner.nextInt();
        double sweetPrice = 1.00;
        double totalPrice = sweetOrder * sweetPrice;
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
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many cheese pasties would you like to order?");
        int cheesePastieOrder = scanner.nextInt();
        double cheesePastiePrice = 1.85;
        double totalPrice = cheesePastieOrder * cheesePastiePrice;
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