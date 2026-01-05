public class ConfigManager {
    private static ConfigManager instance;
    private String currency = "Rs.";

    private ConfigManager() {}

    public static ConfigManager getInstance() {
        if (instance == null) instance = new ConfigManager();
        return instance;
    }

    public String getCurrency() {
        return currency;
    }
}
