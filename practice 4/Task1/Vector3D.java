class Vector3D {
    private double x1, y1, z1;
    private double x2, y2, z2;

    public Vector3D(double x1, double y1, double z1, double x2, double y2, double z2) {
        this.x1 = x1;
        this.y1 = y1;
        this.z1 = z1;
        this.x2 = x2;
        this.y2 = y2;
        this.z2 = z2;
    }

    private double getDx() { return x2 - x1; }
    private double getDy() { return y2 - y1; }
    private double getDz() { return z2 - z1; }

    public Vector3D add(Vector3D other) {
        double newDx = this.getDx() + other.getDx();
        double newDy = this.getDy() + other.getDy();
        double newDz = this.getDz() + other.getDz();

        double endX = this.x1 + newDx;
        double endY = this.y1 + newDy;
        double endZ = this.z1 + newDz;

        return new Vector3D(this.x1, this.y1, this.z1, endX, endY, endZ);
    }

    public double dotProduct(Vector3D other) {
        return this.getDx() * other.getDx() + this.getDy() * other.getDy() + this.getDz() * other.getDz();
    }

    public Vector3D multiply(double scalar) {
        double newDx = this.getDx() * scalar;
        double newDy = this.getDy() * scalar;
        double newDz = this.getDz() * scalar;

        double endX = this.x1 + newDx;
        double endY = this.y1 + newDy;
        double endZ = this.z1 + newDz;

        return new Vector3D(this.x1, this.y1, this.z1, endX, endY, endZ);
    }

    public double length() {
        return Math.sqrt(Math.pow(getDx(), 2) + Math.pow(getDy(), 2) + Math.pow(getDz(), 2));
    }

    public String toString() {
        return "Vector 3D {start = (" + x1 + ", " + y1 + ", " + z1 + "), end = (" + x2 + ", " + y2 + ", " + z2 + ")}";
    }
}
