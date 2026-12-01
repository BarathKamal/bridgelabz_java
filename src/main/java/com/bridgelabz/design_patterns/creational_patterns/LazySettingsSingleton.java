package com.bridgelabz.design_patterns.creational_patterns;

/**
 * Create one settings instance only when it is first requested.
 * Return the same instance for all later calls.
 */
public class LazySettingsSingleton {
static final class Settings { private final java.util.Map<String, String> values = new java.util.HashMap<>();
        // Return the lazily initialized shared settings instance.
        static Settings getInstance() { return Holder.INSTANCE; }
        // Store a setting value under its key.
        void put(String key, String value) { values.put(key, value); }
        // Read a setting value or return null when absent.
        String get(String key) { return values.get(key); }
        // Initialize the singleton only when the nested holder is first accessed.
        private static final class Holder { private static final Settings INSTANCE = new Settings(); }
    }
    // Demonstrate lazy creation and reuse of the settings instance.
    static String sampleSetting() { Settings settings = Settings.getInstance(); settings.put("theme", "dark"); return Settings.getInstance().get("theme"); }

    // Run the lazy singleton example.
    public static void main(String[] args) { System.out.println(sampleSetting()); }
}
