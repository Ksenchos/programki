package practice7.transport.model;

public record Route(String startCity, String endCity, double distance) implements Comparable<Route> {
    public Route {
        if (startCity == null || startCity.trim().isEmpty()) {
            throw new IllegalArgumentException("Начальный город не может быть null");
        }
        if (endCity == null || endCity.trim().isEmpty()) {
            throw new IllegalArgumentException("Конечный город не может быть null");
        }
        if (distance <= 0) {
            throw new IllegalArgumentException("Расстояние должно быть больше нуля");
        }
    }

    public int compareTo(Route other) {
        return Double.compare(this.distance, other.distance);
    }

    public String toString() {
        return startCity + ", " + endCity + " (" + distance + " км)";
    }
}
