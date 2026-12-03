package Practice13;
import java.util.HashMap;
public class Task02 {
    public static void main(String[] args) {
        HashMap<String, Double> currencyRates = new HashMap<>();
        currencyRates.put("USD", 41.2);
        currencyRates.put("EUR", 44.8);
        currencyRates.put("GBP", 52.1);

        System.out.println("100 USD у грн: " + convertToUah(currencyRates, "USD", 100));
        System.out.println("100 JPY у грн: " + convertToUah(currencyRates, "JPY", 100));
        System.out.println("Курс PLN (getOrDefault): " + currencyRates.getOrDefault("PLN", 0.0));
        System.out.println("Чи є курс 44.8: " + currencyRates.containsValue(44.8));
    }

    public static double convertToUah(HashMap<String, Double> rates, String currency, double amount) {
        if (!rates.containsKey(currency)) {
            System.out.println("Попередження: валюта " + currency + " відсутня!");
            return 0.0;
        }
        return amount * rates.get(currency);
    }
}
