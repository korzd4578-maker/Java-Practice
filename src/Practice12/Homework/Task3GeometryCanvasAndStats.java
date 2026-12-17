package Homework;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

abstract class Shape {
    private final String id;
    private final String color;

    public Shape(String id, String color) {
        if (id == null || id.isBlank() || color == null || color.isBlank()) {
            throw new IllegalArgumentException("ID та колір не можуть бути порожніми.");
        }
        this.id = id;
        this.color = color;
    }

    public String getId() { return id; }
    public String getColor() { return color; }
    public abstract double getArea();
    public abstract double getPerimeter();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Shape)) return false;
        Shape other = (Shape) obj;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}

class Circle extends Shape {
    private final double radius;

    public Circle(String id, String color, double radius) {
        super(id, color);
        if (radius <= 0) throw new IllegalArgumentException("Радіус має бути > 0.");
        this.radius = radius;
    }

    @Override public double getArea() { return Math.PI * radius * radius; }
    @Override public double getPerimeter() { return 2 * Math.PI * radius; }

    @Override public String toString() {
        return String.format("Circle[%s, %s, r=%.1f]", getId(), getColor(), radius);
    }
}

class Rectangle extends Shape {
    private final double width;
    private final double height;

    public Rectangle(String id, String color, double width, double height) {
        super(id, color);
        if (width <= 0 || height <= 0) throw new IllegalArgumentException("Сторони мають бути > 0.");
        this.width = width;
        this.height = height;
    }

    @Override public double getArea() { return width * height; }
    @Override public double getPerimeter() { return 2 * (width + height); }

    @Override public String toString() {
        return String.format("Rectangle[%s, %s, %.1fx%.1f]", getId(), getColor(), width, height);
    }
}

class RightTriangle extends Shape {
    private final double legA;
    private final double legB;

    public RightTriangle(String id, String color, double legA, double legB) {
        super(id, color);
        if (legA <= 0 || legB <= 0) throw new IllegalArgumentException("Катети мають бути > 0.");
        this.legA = legA;
        this.legB = legB;
    }

    @Override public double getArea() { return legA * legB / 2; }
    @Override public double getPerimeter() {
        return legA + legB + Math.sqrt(legA * legA + legB * legB);
    }

    @Override public String toString() {
        return String.format("RightTriangle[%s, %s, %.1fx%.1f]", getId(), getColor(), legA, legB);
    }
}

class GeometryCanvas {
    private final String title;
    private final ArrayList<Shape> shapes = new ArrayList<>();
    private final HashSet<String> usedIds = new HashSet<>();

    public GeometryCanvas(String title) { this.title = title; }

    public boolean addShape(Shape shape) {
        if (shape == null || !usedIds.add(shape.getId())) return false;
        shapes.add(shape);
        return true;
    }

    public int removeSmallShapes(double minArea) {
        int removed = 0;
        Iterator<Shape> it = shapes.iterator();
        while (it.hasNext()) {
            Shape shape = it.next();
            if (shape.getArea() < minArea) {
                System.out.printf("  🗑️ Видалено: %s (площа %.2f)%n",
                        shape.getId(), shape.getArea());
                it.remove();
                usedIds.remove(shape.getId());
                removed++;
            }
        }
        return removed;
    }

    public double getTotalArea() {
        double total = 0;
        for (Shape shape : shapes) total += shape.getArea();
        return total;
    }

    public double getTotalPerimeter() {
        double total = 0;
        for (Shape shape : shapes) total += shape.getPerimeter();
        return total;
    }

    public HashSet<String> getUniqueColors() {
        HashSet<String> colors = new HashSet<>();
        for (Shape shape : shapes) colors.add(shape.getColor());
        return colors;
    }

    public ArrayList<Shape> getShapesCopy() { return new ArrayList<>(shapes); }
    public String getTitle() { return title; }
}

public class Task3GeometryCanvasAndStats {
    private static HashSet<String> union(HashSet<String> a, HashSet<String> b) {
        HashSet<String> result = new HashSet<>(a);
        result.addAll(b);
        return result;
    }

    private static HashSet<String> intersection(HashSet<String> a, HashSet<String> b) {
        HashSet<String> result = new HashSet<>(a);
        result.retainAll(b);
        return result;
    }

    private static HashSet<String> difference(HashSet<String> a, HashSet<String> b) {
        HashSet<String> result = new HashSet<>(a);
        result.removeAll(b);
        return result;
    }

    private static void printStats(GeometryCanvas canvas, String label) {
        System.out.printf("%n[%s]%n", label);
        System.out.printf("  Фігур на полотні: %d | Сумарна площа: %.2f | Сумарний периметр: %.2f%n",
                canvas.getShapesCopy().size(), canvas.getTotalArea(), canvas.getTotalPerimeter());
        HashSet<String> colors = canvas.getUniqueColors();
        System.out.printf("  Унікальні кольори [%d]: %s%n", colors.size(), colors);
    }

    public static void main(String[] args) {
        System.out.println("================ 📐 ГЕОМЕТРИЧНЕ ПОЛОТНО: ООП + КОЛЕКЦІЇ 📐 ================");
        GeometryCanvas canvas1 = new GeometryCanvas("Головне полотно");

        Shape[] input = {
            new Circle("C-1", "Red", 3.0),
            new Circle("C-1", "Blue", 5.0),
            new Rectangle("R-1", "Blue", 4.0, 5.0),
            new Rectangle("R-2", "Green", 2.0, 3.0),
            new RightTriangle("T-1", "Red", 3.0, 4.0),
            new RightTriangle("T-2", "Yellow", 6.0, 8.0)
        };

        System.out.println("Додавання фігур на '" + canvas1.getTitle() + "':");
        for (Shape shape : input) {
            if (canvas1.addShape(shape)) {
                System.out.println("  ✅ Додано: " + shape);
            } else {
                System.out.println("  ⚠️ Відхилено (дублікат ID): " + shape.getId());
            }
        }

        printStats(canvas1, "ДО ОЧИЩЕННЯ");
        System.out.println("\n>>> Видалення фігур із площею < 10.0 через Iterator.remove()...");
        canvas1.removeSmallShapes(10.0);
        printStats(canvas1, "ПІСЛЯ ОЧИЩЕННЯ");

        HashSet<String> palette1 = canvas1.getUniqueColors();
        HashSet<String> palette2 = new HashSet<>();
        palette2.add("Blue");
        palette2.add("Yellow");
        palette2.add("Purple");

        System.out.println("\n--- Порівняння палітр (HashSet) ---");
        System.out.printf("  Палітра полотна 2 [%d]:       %s%n", palette2.size(), palette2);
        System.out.printf("  Спільні кольори (C1 ∩ C2):   %s%n", intersection(palette1, palette2));
        System.out.printf("  Тільки на полотні 1 (C1 \\ C2): %s%n", difference(palette1, palette2));
        System.out.printf("  Усі кольори разом (C1 U C2): %s%n", union(palette1, palette2));
        System.out.println("============================================================================");
    }
}
