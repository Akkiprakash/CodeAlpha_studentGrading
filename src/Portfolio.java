import java.util.HashMap;

public class Portfolio {
    private HashMap<String, Integer> holdings;

    public Portfolio() {
        holdings = new HashMap<>();
    }

    public void buyStock(String symbol, int quantity) {
        holdings.put(symbol, holdings.getOrDefault(symbol, 0) + quantity);
    }

    public void sellStock(String symbol, int quantity) {
        if (holdings.containsKey(symbol)) {
            int currentQty = holdings.get(symbol);
            int newQty = currentQty - quantity;
            if (newQty > 0) {
                holdings.put(symbol, newQty);
            } else {
                holdings.remove(symbol);
            }
        } else {
            System.out.println("You do not own any shares of " + symbol);
        }
    }

    public void displayPortfolio() {
        if (holdings.isEmpty()) {
            System.out.println("Your portfolio is empty.");
            return;
        }
        System.out.println("Your Portfolio:");
        for (String symbol : holdings.keySet()) {
            System.out.println(symbol + ": " + holdings.get(symbol) + " shares");
        }
    }
}
