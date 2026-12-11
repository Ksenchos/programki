public class Main {
    public static void main(String[] args) {
        Vector3D v1 = new Vector3D(1, 2, 3, 4, 5, 6);
        Vector3D v2 = new Vector3D(0, 0, 0, 3, 2, 1);

        System.out.println("Вектор 1: " + v1);
        System.out.println("Вектор 2: " + v2);

        Vector3D v3 = v1.add(v2);
        System.out.println("Сложение v1 + v2: " + v3);

        double dot = v1.dotProduct(v2);
        System.out.println("Скалярное произведение v1 * v2: " + dot);

        Vector3D v4 = v1.multiply(2);
        System.out.println("v1, умноженный на 2: " + v4);

        double len = v1.length();
        System.out.printf("Длина v1: %.2f", len);
    }
}
