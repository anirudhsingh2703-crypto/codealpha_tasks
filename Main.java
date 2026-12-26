import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Map<String, Stock> market = new LinkedHashMap<>();
    private static final List<Transaction> transactions = new ArrayList<>();
    private static User user;

    public static void main(String[] args) {
        loadMarket();

        System.out.println("================================");
        System.out.println("       JAVA STOCK PLATFORM");
        System.out.println("================================");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            name = "Investor";
        }
        user = new User(name, 100000.00);
        System.out.println("Welcome, " + user.getName() + "! Starting cash: " + money(user.getCashBalance()));

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    displayMarket();
                    break;
                case 2:
                    buyStock();
                    break;
                case 3:
                    sellStock();
                    break;
                case 4:
                    displayPortfolio();
                    break;
                case 5:
                    displayTransactions();
                    break;
                case 6:
                    updateMarketPrices();
                    break;
                case 7:
                    running = false;
                    System.out.println("Thank you for using the Stock Trading Platform!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1 to 7.");
            }
        }
        scanner.close();
    }

    private static void loadMarket() {
        market.put("TCS", new Stock("TCS", "Tata Consultancy Services", 3850.00));
        market.put("INFY", new Stock("INFY", "Infosys", 1650.00));
        market.put("RELI", new Stock("RELI", "Reliance Industries", 2900.00));
        market.put("HDF", new Stock("HDF", "HDFC Bank", 1750.00));
        market.put("ITC", new Stock("ITC", "ITC Limited", 450.00));
    }

    private static void showMenu() {
        System.out.println("\n------------- MENU -------------");
        System.out.println("1. View market data");
        System.out.println("2. Buy stocks");
        System.out.println("3. Sell stocks");
        System.out.println("4. View portfolio");
        System.out.println("5. View transaction history");
        System.out.println("6. Simulate market price changes");
        System.out.println("7. Exit");
    }

    private static void displayMarket() {
        System.out.println("\n---------------- MARKET DATA ----------------");
        System.out.printf("%-10s %-32s %-15s%n", "Symbol", "Company", "Price (INR)");
        for (Stock stock : market.values()) {
            System.out.printf("%-10s %-32s %-15s%n",
                    stock.getSymbol(), stock.getCompanyName(), money(stock.getPrice()));
        }
    }

    private static void buyStock() {
        Stock stock = askForStock();
        if (stock == null) return;

        int quantity = readInt("Enter quantity to buy: ");
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        double total = stock.getPrice() * quantity;
        System.out.println("Total cost: " + money(total));
        if (user.buy(stock, quantity)) {
            transactions.add(new Transaction("BUY", stock.getSymbol(), quantity, stock.getPrice()));
            System.out.println("Purchase successful. Remaining cash: " + money(user.getCashBalance()));
        } else {
            System.out.println("Purchase failed. Check your quantity and available cash.");
        }
    }

    private static void sellStock() {
        Stock stock = askForStock();
        if (stock == null) return;

        System.out.println("You own " + user.getQuantity(stock.getSymbol()) + " shares of " + stock.getSymbol() + ".");
        int quantity = readInt("Enter quantity to sell: ");

        if (user.sell(stock, quantity)) {
            transactions.add(new Transaction("SELL", stock.getSymbol(), quantity, stock.getPrice()));
            System.out.println("Sale successful. Updated cash: " + money(user.getCashBalance()));
        } else {
            System.out.println("Sale failed. You may not have enough shares, or the quantity is invalid.");
        }
    }

    private static Stock askForStock() {
        System.out.print("Enter stock symbol: ");
        String symbol = scanner.nextLine().trim().toUpperCase();
        Stock stock = market.get(symbol);
        if (stock == null) {
            System.out.println("Stock symbol not found. Please view the market list.");
        }
        return stock;
    }

    private static void displayPortfolio() {
        System.out.println("\n============= " + user.getName().toUpperCase() + "'S PORTFOLIO =============");
        System.out.println("Available cash: " + money(user.getCashBalance()));
        System.out.printf("%-10s %-12s %-15s %-15s%n",
                "Symbol", "Quantity", "Market Price", "Holding Value");

        for (Map.Entry<String, Integer> holding : user.getHoldings().entrySet()) {
            Stock stock = market.get(holding.getKey());
            double value = stock.getPrice() * holding.getValue();
            System.out.printf("%-10s %-12d %-15s %-15s%n",
                    stock.getSymbol(), holding.getValue(), money(stock.getPrice()), money(value));
        }

        if (user.getHoldings().isEmpty()) {
            System.out.println("No stocks in your portfolio yet.");
        }

        double portfolioValue = user.getPortfolioValue(market);
        System.out.println("Total stock value: " + money(portfolioValue));
        System.out.println("Total account value: " + money(user.getCashBalance() + portfolioValue));
    }

    private static void displayTransactions() {
        System.out.println("\n---------------- TRANSACTION HISTORY ----------------");
        if (transactions.isEmpty()) {
            System.out.println("No transactions have been made.");
            return;
        }

        System.out.printf("%-6s %-8s %-10s %-18s %s%n",
                "Type", "Symbol", "Quantity", "Price", "Date and time");
        for (Transaction transaction : transactions) {
            transaction.display();
        }
    }

    private static void updateMarketPrices() {
        System.out.println("\nSimulating a small change in market prices...");
        for (Stock stock : market.values()) {
            // A random movement between -5% and +5% is used for this simulation.
            double changePercent = (Math.random() * 10.0) - 5.0;
            double newPrice = stock.getPrice() * (1.0 + changePercent / 100.0);
            stock.setPrice(newPrice);
            System.out.printf("%s: %+.2f%% -> %s%n",
                    stock.getSymbol(), changePercent, money(stock.getPrice()));
        }
        System.out.println("Market prices updated. Your portfolio value may have changed.");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static String money(double amount) {
        return String.format("Rs. %.2f", amount);
    }
}
