import java.util.HashMap;                              // ADDED

public class boot {
    private String item;
    private int price;
    private String coffeeName;
    private int coffeePrice;

    private static final double MAX_PRICE = 100.0;

    // CHANGED: the VALID_NAME array is replaced by a map of drink name -> price
    private static final HashMap<String, Integer> MENU = new HashMap<>();

    // ADDED: static block fills the map once, when the class loads
    static {
        MENU.put("latte", 5);
        MENU.put("cappuccino", 6);
        MENU.put("espresso", 4);
        MENU.put("americano", 4);
        MENU.put("mocha", 7);
    }

    public boot(String item, int price) {
        this.item = item;
        setPrice(price);
    }

    public boot(String item, int price, String coffeeName, int coffeePrice) {
        this.item = item;
        setPrice(price);
        setCoffeePrice(coffeePrice);
        setCoffeeName(coffeeName);
    }

    public double payAfterTax() {
        double tax = 0.08;
        return price + (price * tax);
    }

    public void setPrice(int price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        if (price > MAX_PRICE) {
            throw new IllegalArgumentException("Price cannot exceed " + MAX_PRICE);
        }
        this.price = price;
    }

    public void setCoffeeName(String coffeeName) {
        if (coffeeName == null) {
            throw new IllegalArgumentException("Coffee name cannot be null.");
        }

        String lowercaseName = coffeeName.trim().toLowerCase();

        // CHANGED: one containsKey check replaces the for loop
        if (!MENU.containsKey(lowercaseName)) {
            throw new IllegalArgumentException(
                "Invalid drink name. Must be one of: " + String.join(", ", MENU.keySet()));
        }
        this.coffeeName = lowercaseName;
    }

    public void setCoffeePrice(int coffeePrice) {
        if (coffeePrice < 0) {
            throw new IllegalArgumentException("Coffee price cannot be negative");
        }
        if (coffeePrice > MAX_PRICE) {
            throw new IllegalArgumentException("Coffee price cannot exceed " + MAX_PRICE);
        }
        this.coffeePrice = coffeePrice;
    }

    // ADDED: looks up the official menu price for the current drink
    public int getMenuPrice() {
        if (coffeeName == null) {
            throw new IllegalStateException("No coffee name has been set.");
        }
        return MENU.get(coffeeName);
    }

    public String getItem() {
        return item;
    }

    public int getPrice() {
        return price;
    }

    public String getCoffeeName() {
        return coffeeName;
    }

    public int getCoffeePrice() {
        return coffeePrice;
    }
}