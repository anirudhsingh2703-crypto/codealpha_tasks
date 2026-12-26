import java.util.LinkedHashMap;
import java.util.Map;

public class User {
    private final String name;
    private double cashBalance;
    private final Map<String, Integer> holdings;

    public User(String name, double startingBalance) {
        this.name = name;
        this.cashBalance = startingBalance;
        this.holdings = new LinkedHashMap<>();
    }

    public String getName() {
        return name;
    }

    public double getCashBalance() {
        return cashBalance;
    }

    public int getQuantity(String symbol) {
        Integer quantity = holdings.get(symbol);
        return quantity == null ? 0 : quantity;
    }

    public Map<String, Integer> getHoldings() {
        return holdings;
    }

    public boolean buy(Stock stock, int quantity) {
        double cost = stock.getPrice() * quantity;
        if (quantity <= 0 || cost > cashBalance) {
            return false;
        }

        cashBalance -= cost;
        holdings.put(stock.getSymbol(), getQuantity(stock.getSymbol()) + quantity);
        return true;
    }

    public boolean sell(Stock stock, int quantity) {
        int owned = getQuantity(stock.getSymbol());
        if (quantity <= 0 || quantity > owned) {
            return false;
        }

        cashBalance += stock.getPrice() * quantity;
        int remaining = owned - quantity;
        if (remaining == 0) {
            holdings.remove(stock.getSymbol());
        } else {
            holdings.put(stock.getSymbol(), remaining);
        }
        return true;
    }

    public double getPortfolioValue(Map<String, Stock> market) {
        double total = 0.0;
        for (Map.Entry<String, Integer> holding : holdings.entrySet()) {
            Stock stock = market.get(holding.getKey());
            if (stock != null) {
                total += stock.getPrice() * holding.getValue();
            }
        }
        return total;
    }
}
