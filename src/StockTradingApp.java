import java.util.Scanner;

public class StockTradingApp {
    public static void main(String[] args) {
        Market market = new Market();
        Portfolio portfolio = new Portfolio();

        // Add some sample stocks to the market
        market.addStock(new Stock("AAPL", "Apple Inc", 198.5));
        market.addStock(new Stock("TSLA", "Tesla Inc", 244.2));
        market.addStock(new Stock("GOOG", "Alphabet Inc", 2731.4));

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nStock Trading Platform Menu:");
            System.out.println("1. Show Market Stocks");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    market.displayMarket();
                    break;
                case 2:
                    System.out.print("Enter stock symbol to buy: ");
                    String buySymbol = scanner.next();
                    Stock buyStock = market.findStockBySymbol(buySymbol);
                    if (buyStock != null) {
                        System.out.print("Enter quantity to buy: ");
                        int qtyBuy = scanner.nextInt();
                        portfolio.buyStock(buySymbol.toUpperCase(), qtyBuy);
                        System.out.println("Bought " + qtyBuy + " shares of " + buySymbol.toUpperCase());
                    } else {
                        System.out.println("Stock symbol not found in market.");
                    }
                    break;
                case 3:
                    System.out.print("Enter stock symbol to sell: ");
                    String sellSymbol = scanner.next();
                    System.out.print("Enter quantity to sell: ");
                    int qtySell = scanner.nextInt();
                    portfolio.sellStock(sellSymbol.toUpperCase(), qtySell);
                    System.out.println("Sold " + qtySell + " shares of " + sellSymbol.toUpperCase());
                    break;
                case 4:
                    portfolio.displayPortfolio();
                    break;
                case 5:
                    System.out.println("Exiting Stock Trading Platform.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        scanner.close();
    }
}
