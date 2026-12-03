package Practice13;
import java.util.HashMap;
public class Task04 {
    public static void main(String[] args) {
        HashMap<String, String> dict = new HashMap<>();
        dict.put("apple", "яблуко");
        dict.put("book", "книга");
        dict.put("car", "автомобіль");
        dict.put("house", "будинок");
        dict.put("water", "вода");
        dict.put("sun", "сонце");

        System.out.println("Apple -> " + translate(dict, "Apple"));
        System.out.println("  BOOK   -> " + translate(dict, "  BOOK  "));
        System.out.println("unknown -> " + translate(dict, "unknown"));
        System.out.println("null -> " + translate(dict, null));
    }

    public static String translate(HashMap<String, String> dict, String word) {
        if (word == null) {
            return "Невідомо";
        }
        String normalized = word.trim().toLowerCase();
        return dict.getOrDefault(normalized, "Переклад не знайдено");
    }
}
