import java.util.*;

public class StockLevel{
    private double _itemPrice;
    private String _itemName;
    private int _itemQuantity;

    public void StockLevel(){
        double itemPrice = _itemPrice;
        String itemName = _itemName;
        int itemQuantity = _itemQuantity;
    }
    
    public void addStock(){
        ArrayList<String> stock = new ArrayList<String>();

        stock.add("Sausage Roll");
        stock.add("Sandwiches");
        stock.add("Sweet stuff");
        stock.add("Cheese pastie");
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
        
        ArrayList<Integer> stockQuantity = new ArrayList<Integer>();
        stockQuantity.add(sausageRolls);
        stockQuantity.add(sandwiches);
        stockQuantity.add(sweet);
        stockQuantity.add(cheesePastie);
    }
}