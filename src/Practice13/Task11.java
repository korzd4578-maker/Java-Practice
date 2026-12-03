package Practice13;
import java.util.HashMap;
import java.util.Map;
public class Task11 {
    public static void main(String[] args) {
        HashMap<String, Integer> results = new HashMap<>();
        results.put("Коваленко", 92);
        results.put("Бондаренко", 55);
        results.put("Ткаченко", 78);
        results.put("Шевченко", 49);
        results.put("Кравченко", 60);
        results.put("Олійник", 85);
        results.put("Мельник", 59);

        HashMap<String, Integer> passed = filterPassed(results, 60);
        System.out.println("Розмір вихідної мапи: " + results.size());
        System.out.println("Студенти, які склали іспит (>= 60): " + passed);
    }

    public static HashMap<String, Integer> filterPassed(HashMap<String, Integer> all, int minScore) {
        HashMap<String, Integer> passed = new HashMap<>();
        for (Map.Entry<String, Integer> entry : all.entrySet()) {
            if (entry.getValue() >= minScore) {
                passed.put(entry.getKey(), entry.getValue());
            }
        }
        return passed;
    }
}
