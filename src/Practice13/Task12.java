package Practice13;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public class Task12 {
    public static void main(String[] args) {
        HashMap<String, String> countryByCity = new HashMap<>();
        countryByCity.put("Київ", "Україна");
        countryByCity.put("Львів", "Україна");
        countryByCity.put("Варшава", "Польща");
        countryByCity.put("Краків", "Польща");
        countryByCity.put("Берлін", "Німеччина");

        System.out.println("Міста України: " + findCitiesByCountry(countryByCity, "Україна"));
        System.out.println("Міста Польщі: " + findCitiesByCountry(countryByCity, "Польща"));
    }

    public static ArrayList<String> findCitiesByCountry(HashMap<String, String> map, String targetCountry) {
        ArrayList<String> result = new ArrayList<>();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getValue().equals(targetCountry)) {
                result.add(entry.getKey());
            }
        }
        return result;
    }
}
