package Practice13;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Arrays;
public class Task28 {
    public static void main(String[] args) {
        ArrayList<Transaction> transactions = new ArrayList<>(Arrays.asList(
                new Transaction("Олег", 1500.0),
                new Transaction("Анна", 3000.0),
                new Transaction("Олег", -400.0),
                new Transaction("Максим", 1000.0),
                new Transaction("Анна", -500.0),
                new Transaction("Олег", 200.0),
                new Transaction("Максим", -250.0),
                new Transaction("Анна", 700.0)
        ));

        HashMap<String, Double> finalBalances = new HashMap<>();
        HashMap<String, Integer> txCounts = new HashMap<>();

        for (Transaction tx : transactions) {
            String client = tx.getClient();
            finalBalances.put(client, finalBalances.getOrDefault(client, 0.0) + tx.getAmount());
            txCounts.put(client, txCounts.getOrDefault(client, 0) + 1);
        }

        String topClient = "";
        double maxBalance = Double.MIN_VALUE;

        for (String client : finalBalances.keySet()) {
            double bal = finalBalances.get(client);
            System.out.println(client + " -> Баланс: " + bal + " грн | Операцій: " + txCounts.get(client));
            if (bal > maxBalance) {
                maxBalance = bal;
                topClient = client;
            }
        }
        System.out.println("Клієнт з найбільшим балансом: " + topClient + " (" + maxBalance + " грн)");
    }
}

class Transaction {
    private String client;
    private double amount;

    public Transaction(String client, double amount) {
        this.client = client;
        this.amount = amount;
    }

    public String getClient() { return client; }
    public double getAmount() { return amount; }
}

