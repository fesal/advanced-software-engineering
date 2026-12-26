public final class AppConfig {
    private static final AppConfig INSTANCE = new AppConfig();

    public final int maxRetries = 3;
    public final boolean emailEnabled = true;
    public final boolean smsEnabled = true;
    private AppConfig() {}
    public static AppConfig getInstance() { return INSTANCE; }
}
