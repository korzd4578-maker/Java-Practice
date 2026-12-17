package Homework;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
public class Task3GeometryRegistry {
    public static void main(String[] args) {
        ShapeRegistry registry = new ShapeRegistry();
        registry.addShape(new GeoCircle("C-1", "Синій", 3.0));
        registry.addShape(new GeoCircle("C-2", "Червоний", 1.5));
        registry.addShape(new Rectangle("R-1", "Синій", 5.0, 4.0));
        registry.addShape(new Rectangle("R-2", "Зелений", 2.0, 3.0));
        registry.addShape(new Rectangle("R-3", "Червоний", 6.0, 3.0));
        System.out.println("Додавання дубліката C-1: " + registry.addShape(new GeoCircle("C-1", "Жовтий", 10.0)));

        System.out.printf("Загальна площа до очищення: %.2f%n", registry.getTotalArea());
        System.out.println("Пошук за ID \"R-1\": " + registry.findById("R-1").getType());

        int removed = registry.removeSmallShapes(10.0);
        System.out.println("Видалено малих фігур: " + removed);
        System.out.printf("Загальна площа після очищення: %.2f%n", registry.getTotalArea());

        System.out.println("Площа за типом: " + registry.getAreaByType());
        System.out.println("Кількість кольорів: " + registry.countByColor());
    }
}

abstract class Shape {
    private String id;
    private String color;

    public Shape(String id, String color) {
        this.id = id;
        this.color = color;
    }

    public String getId() { return id; }
    public String getColor() { return color; }
    public abstract String getType();
    public abstract double getArea();
}

class GeoCircle extends Shape {
    private double radius;

    public GeoCircle(String id, String color, double radius) {
        super(id, color);
        this.radius = radius;
    }

    @Override
    public String getType() { return "Коло"; }

    @Override
    public double getArea() { return Math.round(Math.PI * radius * radius * 100.0) / 100.0; }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(String id, String color, double width, double height) {
        super(id, color);
        this.width = width;
        this.height = height;
    }

    @Override
    public String getType() { return "Прямокутник"; }

    @Override
    public double getArea() { return width * height; }
}

class ShapeRegistry {
    private HashMap<String, Shape> shapesById = new HashMap<>();

    public boolean addShape(Shape s) {
        if (s == null || shapesById.containsKey(s.getId())) return false;
        shapesById.put(s.getId(), s);
        return true;
    }

    public Shape findById(String id) {
        return shapesById.get(id);
    }

    public int removeSmallShapes(double minArea) {
        int removed = 0;
        Iterator<Map.Entry<String, Shape>> it = shapesById.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().getArea() < minArea) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getTotalArea() {
        double sum = 0;
        for (Shape s : shapesById.values()) {
            sum += s.getArea();
        }
        return sum;
    }

    public HashMap<String, Double> getAreaByType() {
        HashMap<String, Double> res = new HashMap<>();
        for (Shape s : shapesById.values()) {
            res.put(s.getType(), res.getOrDefault(s.getType(), 0.0) + s.getArea());
        }
        return res;
    }

    public HashMap<String, Integer> countByColor() {
        HashMap<String, Integer> res = new HashMap<>();
        for (Shape s : shapesById.values()) {
            res.put(s.getColor(), res.getOrDefault(s.getColor(), 0) + 1);
        }
        return res;
    }

    public HashMap<String, Shape> getShapesCopy() {
        return new HashMap<>(shapesById);
    }
}
