package Practice13;
import java.util.HashMap;
import java.util.Map;
public class Task13 {
    public static void main(String[] args) {
        String sentence = "Java це мова і Java це інструмент і Java це круто";
        String[] words = sentence.toLowerCase().split(" ");

        HashMap<String, Integer> wordCounts = new HashMap<>();
        for (String word : words) {
            wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
        }

        String maxWord = "";
        int maxFreq = 0;
        for (Map.Entry<String, Integer> entry : wordCounts.entrySet()) {
            if (entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                maxWord = entry.getKey();
            }
        }

        System.out.println("Таблиця частот: " + wordCounts);
        System.out.println("Найчастіше слово: '" + maxWord + "' (" + maxFreq + " рази)");
    }
}
