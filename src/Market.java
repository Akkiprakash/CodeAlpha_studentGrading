import java.util.ArrayList;

public class Market {
    private ArrayList<Stock> stocks;

    public Market() {
        this.stocks = new ArrayList<>();
    }

    public void addStock(Stock stock) {
        stocks.add(stock);
    }

    public void displayMarket() {
        System.out.println("Market Stocks:");
        for (Stock stock : stocks) {
            System.out.println(stock);
        }
    }

    public Stock findStockBySymbol(String symbol) {
        for (Stock stock : stocks) {
            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }
        return null;
    }
}
