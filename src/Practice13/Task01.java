package Practice13;
import java.util.HashMap;
public class Task01 {
    public static void main(String[] args) {
        HashMap<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Олег", "+380501112233");
        phoneBook.put("Анна", "+380672223344");
        phoneBook.put("Максим", "+380933334455");
        phoneBook.put("Ірина", "+380664445566");

        System.out.println("Номер Анни: " + phoneBook.get("Анна"));
        System.out.println("Номер Тараса: " + phoneBook.get("Тарас"));

        phoneBook.put("Олег", "+380509998877");
        phoneBook.remove("Максим");

        System.out.println("Розмір мапи: " + phoneBook.size());
        System.out.println("Вміст мапи: " + phoneBook);
    }
}
