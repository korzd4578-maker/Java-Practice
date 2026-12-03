package Homework;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
public class Task5MinecraftCraftingHub {
    public static void main(String[] args) {
        PlayerInventory inv = new PlayerInventory();
        inv.addItem(new ResourceItem("WOOD", "Деревина", 0.5), 4);
        inv.addItem(new ResourceItem("IRON", "Залізний злиток", 1.2), 3);
        inv.addItem(new ResourceItem("COAL", "Вугілля", 0.3), 2);

        Recipe swordRecipe = new Recipe("R-SWORD", new CraftedItem("SWORD", "Залізний меч", 2.0, 45));
        swordRecipe.addIngredient("IRON", 2);
        swordRecipe.addIngredient("WOOD", 1);

        Recipe torchRecipe = new Recipe("R-TORCH", new CraftedItem("TORCH", "Смолоскип", 0.4, 10));
        torchRecipe.addIngredient("COAL", 2);
        torchRecipe.addIngredient("WOOD", 1);

        inv.registerRecipe(swordRecipe);
        inv.registerRecipe(torchRecipe);

        System.out.println("Крафт меча #1: " + inv.craft("R-SWORD"));
        System.out.println("Крафт меча #2: " + inv.craft("R-SWORD"));
        System.out.println("Крафт смолоскипа: " + inv.craft("R-TORCH"));

        System.out.println("Очищено порожніх слотів: " + inv.cleanEmptySlots());
        System.out.println("Вага за категоріями: " + inv.getWeightByCategory());
    }
}

abstract class GameItem {
    private String id;
    private String name;
    private double unitWeight;

    public GameItem(String id, String name, double unitWeight) {
        if (unitWeight <= 0) throw new IllegalArgumentException("Вага має бути > 0");
        this.id = id;
        this.name = name;
        this.unitWeight = unitWeight;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getUnitWeight() { return unitWeight; }
    public abstract String getCategory();
}

class ResourceItem extends GameItem {
    public ResourceItem(String id, String name, double unitWeight) {
        super(id, name, unitWeight);
    }

    @Override
    public String getCategory() { return "Ресурс"; }
}

class CraftedItem extends GameItem {
    private int power;

    public CraftedItem(String id, String name, double unitWeight, int power) {
        super(id, name, unitWeight);
        this.power = power;
    }

    public int getPower() { return power; }

    @Override
    public String getCategory() { return "Спорядження"; }
}

class Recipe {
    private String recipeId;
    private CraftedItem result;
    private HashMap<String, Integer> ingredients = new HashMap<>();

    public Recipe(String recipeId, CraftedItem result) {
        this.recipeId = recipeId;
        this.result = result;
    }

    public void addIngredient(String itemId, int qty) {
        if (itemId != null && qty > 0) {
            ingredients.put(itemId, qty);
        }
    }

    public String getRecipeId() { return recipeId; }
    public CraftedItem getResult() { return result; }
    public HashMap<String, Integer> getIngredientsCopy() { return new HashMap<>(ingredients); }
}

class PlayerInventory {
    private HashMap<String, GameItem> catalog = new HashMap<>();
    private HashMap<String, Integer> quantities = new HashMap<>();
    private HashMap<String, Recipe> recipes = new HashMap<>();

    public void addItem(GameItem item, int count) {
        if (item == null || count <= 0) return;
        catalog.putIfAbsent(item.getId(), item);
        quantities.put(item.getId(), quantities.getOrDefault(item.getId(), 0) + count);
    }

    public void registerRecipe(Recipe recipe) {
        if (recipe != null) {
            recipes.put(recipe.getRecipeId(), recipe);
        }
    }

    public boolean canCraft(String recipeId) {
        Recipe r = recipes.get(recipeId);
        if (r == null) return false;
        for (Map.Entry<String, Integer> req : r.getIngredientsCopy().entrySet()) {
            if (quantities.getOrDefault(req.getKey(), 0) < req.getValue()) {
                return false;
            }
        }
        return true;
    }

    public boolean craft(String recipeId) {
        if (!canCraft(recipeId)) return false;
        Recipe r = recipes.get(recipeId);
        for (Map.Entry<String, Integer> req : r.getIngredientsCopy().entrySet()) {
            quantities.put(req.getKey(), quantities.get(req.getKey()) - req.getValue());
        }
        addItem(r.getResult(), 1);
        return true;
    }

    public int cleanEmptySlots() {
        int cleaned = 0;
        Iterator<Map.Entry<String, Integer>> it = quantities.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() <= 0) {
                it.remove();
                cleaned++;
            }
        }
        return cleaned;
    }

    public HashMap<String, Double> getWeightByCategory() {
        HashMap<String, Double> weights = new HashMap<>();
        for (Map.Entry<String, Integer> entry : quantities.entrySet()) {
            GameItem item = catalog.get(entry.getKey());
            if (item != null) {
                double itemTotalWeight = item.getUnitWeight() * entry.getValue();
                double current = weights.getOrDefault(item.getCategory(), 0.0);
                weights.put(item.getCategory(), Math.round((current + itemTotalWeight) * 100.0) / 100.0);
            }
        }
        return weights;
    }
}
