package Practice13;
import java.util.HashMap;
import java.util.Map;
public class Task16 {
    public static void main(String[] args) {
        String[] categories = {"Їжа", "Техніка", "Їжа", "Одяг", "Техніка", "Їжа"};
        double[] amounts = {250.0, 12000.0, 180.5, 1500.0, 4500.0, 320.0};

        HashMap<String, Double> totalByCategory = new HashMap<>();
        for (int i = 0; i < categories.length; i++) {
            String cat = categories[i];
            totalByCategory.put(cat, totalByCategory.getOrDefault(cat, 0.0) + amounts[i]);
        }

        String topCategory = "";
        double maxAmount = 0;
        for (Map.Entry<String, Double> entry : totalByCategory.entrySet()) {
            if (entry.getValue() > maxAmount) {
                maxAmount = entry.getValue();
                topCategory = entry.getKey();
            }
        }

        System.out.println("Витрати по категоріях: " + totalByCategory);
        System.out.println("Категорія з найбільшими витратами: " + topCategory + " (" + maxAmount + " грн)");
    }
}
