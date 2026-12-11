public record Route(String startCity, String endCity, double distance) implements Comparable<Route> {
    public int compareTo(Route other) {
        return Double.compare(this.distance, other.distance);
    }

    public String toString() {
        return startCity + ", " + endCity + " (" + distance + " км)";
    }
}
