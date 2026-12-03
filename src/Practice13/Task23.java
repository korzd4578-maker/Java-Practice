package Practice13;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
public class Task23 {
    public static void main(String[] args) {
        HashMap<String, Shape23> canvas = new HashMap<>();
        canvas.put("C-1", new Circle23("C-1", 3.0));
        canvas.put("C-2", new Circle23("C-2", 1.5));
        canvas.put("R-1", new Rectangle23("R-1", 5.0, 4.0));
        canvas.put("R-2", new Rectangle23("R-2", 2.0, 3.0));

        System.out.println("Пошук C-1 площа: " + canvas.get("C-1").getArea());

        double totalArea = 0;
        for (Shape23 s : canvas.values()) {
            totalArea += s.getArea();
        }
        System.out.printf("Сумарна площа всіх фігур: %.2f%n", totalArea);

        Iterator<Map.Entry<String, Shape23>> it = canvas.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().getArea() < 15.0) {
                it.remove();
            }
        }
        System.out.println("Фігури з площею >= 15.0: " + canvas.keySet());
    }
}

abstract class Shape23 {
    private String id;
    public Shape23(String id) { this.id = id; }
    public String getId() { return id; }
    public abstract double getArea();
}

class Circle23 extends Shape23 {
    private double radius;
    public Circle23(String id, double radius) {
        super(id);
        this.radius = radius;
    }
    @Override
    public double getArea() { return Math.PI * radius * radius; }
}

class Rectangle23 extends Shape23 {
    private double width, height;
    public Rectangle23(String id, double width, double height) {
        super(id);
        this.width = width;
        this.height = height;
    }
    @Override
    public double getArea() { return width * height; }
    }


