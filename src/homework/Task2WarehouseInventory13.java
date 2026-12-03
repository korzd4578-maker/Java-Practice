package Homework;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
public class Task2WarehouseInventory13 {
    public static void main(String[] args) {
        Warehouse warehouse = new Warehouse();
        warehouse.addProduct(new Product("SKU-1", "Ноутбук Lenovo", 28000.0), 3);
        warehouse.addProduct(new Product("SKU-2", "Мишка Logitech", 1200.0), 5);
        warehouse.addProduct(new Product("SKU-3", "Клавіатура Keychron", 3500.0), 2);
        warehouse.addProduct(new Product("SKU-4", "Кабель USB-C", 250.0), 4);

        System.out.printf("Початкова вартість складу: %.2f грн%n", warehouse.getTotalInventoryValue());

        warehouse.restock("SKU-2", 3);
        warehouse.sell("SKU-1", 1);
        warehouse.sell("SKU-3", 2);
        System.out.println("Продаж SKU-4 (10 шт.): " + warehouse.sell("SKU-4", 10));
        warehouse.sell("SKU-4", 4);

        int removed = warehouse.removeOutOfStock();
        System.out.println("Видалено позицій із залишком 0: " + removed);
        System.out.printf("Підсумкова вартість складу: %.2f грн%n", warehouse.getTotalInventoryValue());
    }
}

class Product {
    private String sku;
    private String name;
    private double price;

    public Product(String sku, String name, double price) {
        if (price <= 0) throw new IllegalArgumentException("Ціна має бути більшою за 0");
        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    public String getSku() { return sku; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return name + " (" + price + " грн)";
    }
}

class Warehouse {
    private HashMap<String, Product> catalog = new HashMap<>();
    private HashMap<String, Integer> stock = new HashMap<>();

    public boolean addProduct(Product p, int initialQty) {
        if (p == null || initialQty < 0 || catalog.containsKey(p.getSku())) {
            return false;
        }
        catalog.put(p.getSku(), p);
        stock.put(p.getSku(), initialQty);
        return true;
    }

    public boolean restock(String sku, int amount) {
        if (!catalog.containsKey(sku) || amount <= 0) return false;
        stock.put(sku, stock.getOrDefault(sku, 0) + amount);
        return true;
    }

    public boolean sell(String sku, int qty) {
        int current = stock.getOrDefault(sku, 0);
        if (qty <= 0 || current < qty) return false;
        stock.put(sku, current - qty);
        return true;
    }

    public int removeOutOfStock() {
        int removed = 0;
        Iterator<Map.Entry<String, Integer>> it = stock.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() == 0) {
                catalog.remove(entry.getKey());
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getTotalInventoryValue() {
        double total = 0;
        for (Map.Entry<String, Integer> entry : stock.entrySet()) {
            Product p = catalog.get(entry.getKey());
            if (p != null) {
                total += p.getPrice() * entry.getValue();
            }
        }
        return total;
    }

    public HashMap<String, Integer> getStockCopy() {
        return new HashMap<>(stock);
    }
}
