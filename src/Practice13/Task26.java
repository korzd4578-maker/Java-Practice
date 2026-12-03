package Practice13;
import java.util.HashMap;
import java.util.HashSet;
public class Task26 {
    public static void main(String[] args) {
        HashMap<String, HashSet<String>> eventVisitors = new HashMap<>();
        registerVisitor(eventVisitors, "Java Meetup", "Олег");
        registerVisitor(eventVisitors, "Java Meetup", "Олег"); // дублікат
        registerVisitor(eventVisitors, "Java Meetup", "Ірина");
        registerVisitor(eventVisitors, "Hackathon", "Ірина");
        registerVisitor(eventVisitors, "Hackathon", "Тарас");

        HashSet<String> commonVisitors = new HashSet<>(eventVisitors.get("Java Meetup"));
        commonVisitors.retainAll(eventVisitors.get("Hackathon"));

        System.out.println("Java Meetup: " + eventVisitors.get("Java Meetup"));
        System.out.println("Hackathon: " + eventVisitors.get("Hackathon"));
        System.out.println("Спільні відвідувачі обох подій: " + commonVisitors);
    }

    public static void registerVisitor(HashMap<String, HashSet<String>> map, String event, String visitor) {
        map.putIfAbsent(event, new HashSet<>());
        map.get(event).add(visitor);
    }
}
