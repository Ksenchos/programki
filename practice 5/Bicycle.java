import java.util.Objects;

class Bicycle extends MovingObject {
    private String type;

    public Bicycle(String name, double distance, double time, String type) {
        super(name, distance, time);
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Тип велосипеда не может быть пустым");
        }

        this.type = type;
    }

    public double calculateSpeed() {
        double baseSpeed = getDistance() / getTime();
        double efficiencyCoefficient = 1.0;
        return Math.round((baseSpeed * efficiencyCoefficient) * 100.0) / 100.0;
    }

    public String getInfo() {
        return super.getInfo() + ", Тип велосипеда: " + type;
    }

    public String toString() {
        return super.toString() + ", Bicycle{type=" + type + "}";
    }

    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Bicycle bicycle = (Bicycle) o;
        return Objects.equals(type, bicycle.type);
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), type);
    }
}
