package Practice13;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
public class Task22 {
    public static void main(String[] args) {
        StoreCatalog catalog = new StoreCatalog();
        catalog.addProduct(new Product22("SKU-1", "Мишка", 900.0));
        catalog.addProduct(new Product22("SKU-2", "Ноутбук", 32000.0));
        catalog.addProduct(new Product22("SKU-3", "Клавіатура", 2100.0));

        System.out.println("Пошук SKU-2: " + catalog.findBySku("SKU-2"));
        catalog.removeExpensive(5000.0);
        System.out.println("Середня ціна після видалення дорогих: " + catalog.getAveragePrice());
    }
}

class Product22 {
    private String sku;
    private String name;
    private double price;

    public Product22(String sku, String name, double price) {
        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    public String getSku() { return sku; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return name + " (" + price + " грн)";
    }
}

class StoreCatalog {
    private HashMap<String, Product22> productsBySku = new HashMap<>();

    public boolean addProduct(Product22 p) {
        if (p == null || productsBySku.containsKey(p.getSku())) {
            return false;
        }
        productsBySku.put(p.getSku(), p);
        return true;
    }

    public Product22 findBySku(String sku) {
        return productsBySku.get(sku);
    }

    public void removeExpensive(double maxPrice) {
        Iterator<Map.Entry<String, Product22>> it = productsBySku.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().getPrice() > maxPrice) {
                it.remove();
            }
        }
    }

    public double getAveragePrice() {
        if (productsBySku.isEmpty()) return 0.0;
        double sum = 0;
        for (Product22 p : productsBySku.values()) {
            sum += p.getPrice();
        }
        return sum / productsBySku.size();
    }
}
