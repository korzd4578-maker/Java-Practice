package Practice13;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
public class Task19 {
    public static void main(String[] args) {
        HashMap<String, Student19> registry = new HashMap<>();
        registry.put("ST-101", new Student19("ST-101", "Олег Коваль", 85.0));
        registry.put("ST-102", new Student19("ST-102", "Ірина Савчук", 74.5));
        registry.put("ST-103", new Student19("ST-103", "Денис Бондар", 52.0));
        registry.put("ST-104", new Student19("ST-104", "Марія Лисенко", 58.0));

        Student19 st = registry.get("ST-102");
        if (st != null) {
            st.setGpa(91.0);
        }

        Iterator<Map.Entry<String, Student19>> it = registry.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().getGpa() < 60.0) {
                it.remove();
            }
        }
        System.out.println("Реєстр після відрахування (< 60.0): " + registry);
    }
}

class Student19 {
    private String id;
    private String fullName;
    private double gpa;

    public Student19(String id, String fullName, double gpa) {
        this.id = id;
        this.fullName = fullName;
        this.gpa = gpa;
    }

    public String getId() { return id; }
    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    @Override
    public String toString() {
        return fullName + " (GPA: " + gpa + ")";
    }
}
