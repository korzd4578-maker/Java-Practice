package Practice13;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
public class Task10 {
    public static void main(String[] args) {
        HashMap<String, Integer> stock = new HashMap<>();
        stock.put("Телевізор", 4);
        stock.put("Пульт", 0);
        stock.put("Кабель HDMI", 15);
        stock.put("Кронштейн", 0);
        stock.put("Колонки", 2);
        stock.put("Антена", 7);

        try {
            for (String key : stock.keySet()) {
                if (stock.get(key) == 0) {
                    stock.remove(key);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Виникла очікувана помилка: " + e);
        }

        Iterator<Map.Entry<String, Integer>> it = stock.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() <= 0) {
                it.remove();
            }
        }
        System.out.println("Мапа після безпечного видалення через Iterator: " + stock);
    }
}
