package Practice13;
import java.util.HashMap;
public class Task06 {
    public static void main(String[] args) {
        HashMap<String, Integer> bonuses = new HashMap<>();
        addPoints(bonuses, "Олег", 50);
        addPoints(bonuses, "Олег", 30);
        addPoints(bonuses, "Анна", 25);

        System.out.println("Після нарахування: " + bonuses);
        System.out.println("Списання 60 в Олега: " + spendPoints(bonuses, "Олег", 60));
        System.out.println("Списання 40 в Анни: " + spendPoints(bonuses, "Анна", 40));
        System.out.println("Фінальний баланс: " + bonuses);
    }

    public static void addPoints(HashMap<String, Integer> map, String client, int points) {
        if (points > 0) {
            map.put(client, map.getOrDefault(client, 0) + points);
        }
    }

    public static boolean spendPoints(HashMap<String, Integer> map, String client, int cost) {
        int current = map.getOrDefault(client, 0);
        if (cost > 0 && current >= cost) {
            map.put(client, current - cost);
            return true;
        }
        return false;
    }
}
