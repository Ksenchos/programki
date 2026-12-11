import java.util.Objects;

abstract class MovingObject implements Comparable<MovingObject> {
    private String name;
    private double distance;
    private double time;

    public MovingObject(String name, double distance, double time) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название не может быть пустым");
        }
        if (distance < 0) {
            throw new IllegalArgumentException("Расстояние не может быть отрицательным");
        }
        if (time <= 0) {
            throw new IllegalArgumentException("Время должно быть больше нуля");
        }

        this.name = name;
        this.distance = distance;
        this.time = time;
    }

    public double getDistance() { return distance; }
    public double getTime() { return time; }

    public abstract double calculateSpeed();

    public int compareTo(MovingObject other) {
        return Double.compare(other.calculateSpeed(), this.calculateSpeed());
    }

    public String getInfo() {
        return "Объект: " + name + ", Расстояние: " + distance + " м, Время: " + time + " с";
    }

    public String toString() {
        return "MovingObject{name=" + name + ", distance=" + distance + ", time=" + time + "}";
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MovingObject that = (MovingObject) o;
        return Double.compare(that.distance, distance) == 0 && Double.compare(that.time, time) == 0 && Objects.equals(name, that.name);
    }

    public int hashCode() {
        return Objects.hash(name, distance, time);
    }
}
