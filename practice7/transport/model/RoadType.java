package practice7.transport.model;

public enum RoadType {
    HIGHWAY("Трасса", 1.2),
    CITY("Город", 0.8),
    OFFROAD("Бездорожье", 0.5);

    private final String description;
    private final double speedMultiplier;

    RoadType(String description, double speedMultiplier) {
        this.description = description;
        this.speedMultiplier = speedMultiplier;
    }

    public String getDescription() { return description; }
    public double getSpeedMultiplier() { return speedMultiplier; }
}
