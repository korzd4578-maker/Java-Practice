package Practice13;
import java.util.HashMap;
import java.util.Map;
public class Task27 {
    public static void main(String[] args) {
        HashMap<String, Vector2D> vectors = new HashMap<>();
        vectors.put("v1", new Vector2D(3.0, 4.0));
        vectors.put("v2", new Vector2D(1.0, 2.0));
        vectors.put("v3", new Vector2D(6.0, 8.0));
        vectors.put("v4", new Vector2D(0.0, 5.0));
        vectors.put("v5", new Vector2D(2.0, 2.0));

        HashMap<String, Double> lengths = new HashMap<>();
        String maxName = "";
        double maxLen = -1;

        for (Map.Entry<String, Vector2D> entry : vectors.entrySet()) {
            double len = Math.round(entry.getValue().length() * 100.0) / 100.0;
            lengths.put(entry.getKey(), len);
            if (len > maxLen) {
                maxLen = len;
                maxName = entry.getKey();
            }
        }

        System.out.println("Довжини векторів: " + lengths);
        System.out.println("Вектор з максимальною довжиною: " + maxName + " (" + maxLen + ")");
    }
}

class Vector2D {
    private double x;
    private double y;

    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double length() {
        return Math.sqrt(x * x + y * y);
    }
}
