package Practice13;
import java.util.HashMap;
import java.util.Map;
public class Task17 {
    public static void main(String[] args) {
        HashMap<String, Integer> warehouseA = new HashMap<>();
        warehouseA.put("Ноутбук", 4);
        warehouseA.put("Мишка", 10);

        HashMap<String, Integer> warehouseB = new HashMap<>();
        warehouseB.put("Мишка", 8);
        warehouseB.put("Монітор", 6);

        HashMap<String, Integer> combined = mergeStocks(warehouseA, warehouseB);
        System.out.println("Склад А: " + warehouseA);
        System.out.println("Склад B: " + warehouseB);
        System.out.println("Об'єднаний склад: " + combined);
    }

    public static HashMap<String, Integer> mergeStocks(HashMap<String, Integer> a, HashMap<String, Integer> b) {
        HashMap<String, Integer> merged = new HashMap<>(a);
        for (Map.Entry<String, Integer> entry : b.entrySet()) {
            merged.put(entry.getKey(), merged.getOrDefault(entry.getKey(), 0) + entry.getValue());
        }
        return merged;
    }
}
