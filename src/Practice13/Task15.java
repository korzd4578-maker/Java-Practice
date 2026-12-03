package Practice13;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
public class Task15 {
    public static void main(String[] args) {
        ArrayList<String> ballots = new ArrayList<>(Arrays.asList(
                "Анна", "Максим", "Анна", "Олег", "Анна", "Максим",
                "Анна", "Олег", "Максим", "Анна", "Максим", "Анна"
        ));

        HashMap<String, Integer> tally = new HashMap<>();
        for (String name : ballots) {
            tally.put(name, tally.getOrDefault(name, 0) + 1);
        }

        String winner = "";
        int maxVotes = 0;
        for (Map.Entry<String, Integer> entry : tally.entrySet()) {
            double pct = (entry.getValue() * 100.0) / ballots.size();
            System.out.printf("%s: %d голосів (%.1f%%)%n", entry.getKey(), entry.getValue(), pct);
            if (entry.getValue() > maxVotes) {
                maxVotes = entry.getValue();
                winner = entry.getKey();
            }
        }
        System.out.println("Переможець голосування: " + winner);
    }
}
