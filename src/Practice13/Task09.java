package Practice13;
import java.util.HashMap;
import java.util.Map;
public class Task09 {
    public static void main(String[] args) {
        HashMap<String, Double> prices = new HashMap<>();
        prices.put("Ноутбук", 30000.0);
        prices.put("Мишка", 1000.0);
        prices.put("Клавіатура", 2500.0);
        prices.put("Монітор", 8000.0);
        prices.put("Навушники", 1500.0);

        applyPercentChange(prices, 10.0);
        System.out.println("Після підвищення на +10%: " + prices);

        applyPercentChange(prices, -5.0);
        System.out.println("Після зниження на -5%: " + prices);
    }

    public static void applyPercentChange(HashMap<String, Double> prices, double percent) {
        for (Map.Entry<String, Double> entry : prices.entrySet()) {
            double newPrice = entry.getValue() * (1 + percent / 100.0);
            entry.setValue(Math.round(newPrice * 100.0) / 100.0);
        }
    }
}
