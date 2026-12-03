package Practice13;
import java.util.HashMap;
import java.util.Map;
public class Task08 {
    public static void main(String[] args) {
        HashMap<String, Double> menu = new HashMap<>();
        menu.put("Борщ", 110.0);
        menu.put("Стейк Рібай", 450.0);
        menu.put("Кава Еспресо", 45.0);
        menu.put("Паста Карбонара", 190.0);
        menu.put("Чізкейк", 125.0);
        menu.put("Салат Грецький", 140.0);

        String maxDish = "", minDish = "";
        double maxPrice = Double.MIN_VALUE;
        double minPrice = Double.MAX_VALUE;
        double total = 0;

        for (Map.Entry<String, Double> entry : menu.entrySet()) {
            double price = entry.getValue();
            total += price;
            if (price > maxPrice) {
                maxPrice = price;
                maxDish = entry.getKey();
            }
            if (price < minPrice) {
                minPrice = price;
                minDish = entry.getKey();
            }
        }

        System.out.println("Найдорожча страва: " + maxDish + " (" + maxPrice + " грн)");
        System.out.println("Найдешевша страва: " + minDish + " (" + minPrice + " грн)");
        System.out.printf("Середня ціна: %.2f грн%n", total / menu.size());
    }
}
