package Practice13;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
public class Task29 {
    public static void main(String[] args) {
        HashMap<String, Integer> inventory = new HashMap<>();
        inventory.put("Wood", 5);
        inventory.put("Iron", 3);
        inventory.put("Coal", 2);

        HashMap<String, Integer> swordRecipe = new HashMap<>();
        swordRecipe.put("Iron", 2);
        swordRecipe.put("Wood", 1);

        System.out.println("Спроба крафту #1: " + craftItem(inventory, swordRecipe));
        System.out.println("Інвентар після #1: " + inventory);

        System.out.println("Спроба крафту #2: " + craftItem(inventory, swordRecipe));
        System.out.println("Інвентар після #2: " + inventory);
    }

    public static boolean craftItem(HashMap<String, Integer> inv, HashMap<String, Integer> recipe) {
        for (Map.Entry<String, Integer> req : recipe.entrySet()) {
            if (inv.getOrDefault(req.getKey(), 0) < req.getValue()) {
                return false;
            }
        }
        for (Map.Entry<String, Integer> req : recipe.entrySet()) {
            inv.put(req.getKey(), inv.get(req.getKey()) - req.getValue());
        }
        Iterator<Map.Entry<String, Integer>> it = inv.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() == 0) {
                it.remove();
            }
        }
        return true;
    }
}
