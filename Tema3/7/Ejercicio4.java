import java.util.Arrays;

public class Ejercicio4 {
    public static void main(String[] args) {
        int[] primero = { 4, 8, 15, 1 };
        int[] segundo = { 7, 2, 11, 18 };

        int[] masLargo = primero.length >= segundo.length ? primero : segundo;
        int[] resultado = new int[masLargo.length];

        for (int i = 0; i < resultado.length; i++) {
            if (i < primero.length && i < segundo.length) {
                resultado[i] = Math.max(primero[i], segundo[i]);
            } else {
                resultado[i] = masLargo[i];
            }
        }

        System.out.println("Array resultante: " + Arrays.toString(resultado));
    }
}