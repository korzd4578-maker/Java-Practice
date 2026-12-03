package Practice13;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public class Task25 {
    public static void main(String[] args) {
        HashMap<String, ArrayList<String>> groups = new HashMap<>();
        addStudentToGroup(groups, "КН-11", "Іван Петренко");
        addStudentToGroup(groups, "КН-11", "Олена Коваль");
        addStudentToGroup(groups, "КН-12", "Максим Сидоренко");
        addStudentToGroup(groups, "ІПЗ-11", "Анна Ткачук");
        addStudentToGroup(groups, "ІПЗ-11", "Денис Бондар");
        addStudentToGroup(groups, "ІПЗ-11", "Софія Мельник");

        for (Map.Entry<String, ArrayList<String>> entry : groups.entrySet()) {
            System.out.println("Група " + entry.getKey() + " (" + entry.getValue().size() + " студ.): " + entry.getValue());
        }
    }

    public static void addStudentToGroup(HashMap<String, ArrayList<String>> groups, String groupName, String studentName) {
        if (!groups.containsKey(groupName)) {
            groups.put(groupName, new ArrayList<>());
        }
        groups.get(groupName).add(studentName);
    }
}
