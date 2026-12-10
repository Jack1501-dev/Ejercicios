public class Ejercicio4 {

    public static String convierteArrayEnString(int[] a) {
        StringBuilder resultado = new StringBuilder();

        for (int num : a) {
            resultado.append(num);
        }
        return resultado.toString();
    }

    public static void main(String[] args) {
        int[] a1 = {6, 2, 5, 0, 1};
        int[] a2 = {8};
        int[] a3 = {};

        System.out.println("Array {6, 2, 5, 0, 1} -> \"" + convierteArrayEnString(a1) + "\"");
        System.out.println("Array {8} -> \"" + convierteArrayEnString(a2) + "\"");
        System.out.println("Array {} -> \"" + convierteArrayEnString(a3) + "\"");
    }
}