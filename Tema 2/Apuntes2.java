public class Apuntes2 {
    public static void main(String[] args) {
        int cantidad = 0;

        for (int j = 0; j <= 100; j += 2) {
            for (int i = 0; i <= 10; i += 3) {
                cantidad++;
            }
            cantidad++;
        }

        System.out.println(cantidad); // 255
    }
}