package Practice13;
import java.util.HashMap;
public class Task05 {
    public static void main(String[] args) {
        HashMap<String, String> credentials = new HashMap<>();
        credentials.put("admin", "admin123");
        credentials.put("ivan", "pass2026");
        credentials.put("olena", "qwerty");
        credentials.put("guest", "guest");

        System.out.println(login(credentials, "unknown", "123"));
        System.out.println(login(credentials, "ivan", "wrong"));
        System.out.println(login(credentials, "ivan", "pass2026"));
    }

    public static String login(HashMap<String, String> db, String user, String pass) {
        if (!db.containsKey(user)) {
            return "Користувача не знайдено";
        }
        if (db.get(user).equals(pass)) {
            return "Вхід успішний";
        }
        return "Невірний пароль";
    }
}
