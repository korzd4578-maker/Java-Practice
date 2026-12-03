package Practice13;
import java.util.HashMap;
import java.util.Map;
public class Task18 {
    public static void main(String[] args) {
        HashMap<String, Integer> warehouse = new HashMap<>();
        warehouse.put("Телефон", 5);
        warehouse.put("Навушники", 2);
        warehouse.put("Чохол", 10);

        HashMap<String, Integer> order = new HashMap<>();
        order.put("Телефон", 2);
        order.put("Навушники", 3);

        if (canFulfillOrder(warehouse, order)) {
            for (Map.Entry<String, Integer> entry : order.entrySet()) {
                warehouse.put(entry.getKey(), warehouse.get(entry.getKey()) - entry.getValue());
            }
            System.out.println("Замовлення виконано! Залишки на складі: " + warehouse);
        }
    }

    public static boolean canFulfillOrder(HashMap<String, Integer> warehouse, HashMap<String, Integer> order) {
        boolean possible = true;
        for (Map.Entry<String, Integer> entry : order.entrySet()) {
            int inStock = warehouse.getOrDefault(entry.getKey(), 0);
            if (inStock < entry.getValue()) {
                System.out.println("Не вистачає товару: " + entry.getKey() + " (є " + inStock + ", потрібно " + entry.getValue() + ")");
                possible = false;
            }
        }
        return possible;
    }
}
