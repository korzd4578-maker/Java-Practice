package Practice13;
import java.util.HashMap;
public class Task21 {
    public static void main(String[] args) {
        ConfigManager cfg = new ConfigManager();
        cfg.setParam("db.url", "jdbc:postgresql://localhost:5432/app");
        cfg.setParam("app.mode", "production");

        HashMap<String, String> copy = cfg.getAllParamsCopy();
        copy.clear();

        System.out.println("Розмір копії після clear(): " + copy.size());
        System.out.println("Параметр усередині ConfigManager: " + cfg.getParam("app.mode", "default"));
    }
}

class ConfigManager {
    private HashMap<String, String> params = new HashMap<>();

    public void setParam(String key, String value) {
        if (key != null && !key.trim().isEmpty()) {
            params.put(key, value);
        }
    }

    public String getParam(String key, String defaultValue) {
        return params.getOrDefault(key, defaultValue);
    }

    public HashMap<String, String> getAllParamsCopy() {
        return new HashMap<>(params);
    }
}
