package Practice13;
import java.util.HashMap;
import java.util.Map;
public class Task07 {
    public static void main(String[] args) {
        HashMap<String, Integer> grades = new HashMap<>();
        grades.put("Java", 95);
        grades.put("Алгоритми", 84);
        grades.put("Бази даних", 90);
        grades.put("Математика", 78);
        grades.put("Англійська", 88);

        System.out.println("1. Предмети (keySet):");
        for (String subject : grades.keySet()) {
            System.out.println(" - " + subject);
        }

        int sum = 0;
        for (Integer grade : grades.values()) {
            sum += grade;
        }
        System.out.printf("2. Сума балів: %d, Середній бал: %.2f%n", sum, (double) sum / grades.size());

        System.out.println("3. Таблиця (entrySet):");
        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            System.out.println(" " + entry.getKey() + ": " + entry.getValue());
        }
    }
}
