package Practice13;
import java.util.HashMap;
public class Task14 {
    public static void main(String[] args) {
        System.out.println("listen & silent -> " + areAnagrams("listen", "silent"));
        System.out.println("Java & avaj -> " + areAnagrams("Java", "avaj"));
        System.out.println("hello & world -> " + areAnagrams("hello", "world"));
    }

    public static HashMap<Character, Integer> countChars(String text) {
        HashMap<Character, Integer> map = new HashMap<>();
        String normalized = text.replace(" ", "").toLowerCase();
        for (char ch : normalized.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        return map;
    }

    public static boolean areAnagrams(String a, String b) {
        return countChars(a).equals(countChars(b));
    }
}
