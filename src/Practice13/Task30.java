package Practice13;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
public class Task30 {
    public static void main(String[] args) {
        runFinalSummary();
    }

    public static void runFinalSummary() {
        HashMap<String, Product22> catalog = new HashMap<>();
        catalog.put("A1", new Product22("A1", "Книга Java", 650.0));
        catalog.put("A2", new Product22("A2", "Блокнот", 120.0));

        HashMap<String, Integer> salesCount = new HashMap<>();
        salesCount.put("A1", salesCount.getOrDefault("A1", 0) + 3);
        salesCount.put("A2", salesCount.getOrDefault("A2", 0) + 1);

        Iterator<Map.Entry<String, Integer>> it = salesCount.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() < 2) {
                it.remove();
            }
        }

        ConfigManager manager = new ConfigManager();
        manager.setParam("version", "1.0");
        HashMap<String, String> copy = manager.getAllParamsCopy();
        copy.clear();

        HashMap<String, Shape23> shapes = new HashMap<>();
        shapes.put("S1", new Circle23("S1", 2.0));
        shapes.put("S2", new Rectangle23("S2", 3.0, 4.0));

        System.out.println("Популярні товари: " + salesCount);
        System.out.println("Захищений параметр: " + manager.getParam("version", "none"));
        System.out.println("Площа S2: " + shapes.get("S2").getArea());
    }
}
