public class Ejercicio6 {

    public static int[] generaArrayInt(int n, int min, int max) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = (int) (Math.random() * (max - min + 1)) + min;
        }
        return a;
    }

    public static int minimoArrayInt(int[] a) {
        int min = a[0];
        for (int num : a) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }

    public static int maximoArrayInt(int[] a) {
        int max = a[0];
        for (int num : a) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    public static double mediaArrayInt(int[] a) {
        int suma = 0;
        for (int num : a) {
            suma += num;
        }
        return (double) suma / a.length;
    }

    public static boolean estaEnArrayInt(int[] a, int n) {
        for (int num : a) {
            if (num == n) {
                return true;
            }
        }
        return false;
    }

    public static int posicionEnArray(int[] a, int n) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == n) {
                return i;
            }
        }
        return -1;
    }

    public static int[] volteaArrayInt(int[] a) {
        int[] res = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            res[i] = a[a.length - 1 - i];
        }
        return res;
    }

    public static int[] rotaDerechaArrayInt(int[] a, int n) {
        int len = a.length;
        int[] res = new int[len];
        for (int i = 0; i < len; i++) {
            res[(i + n) % len] = a[i];
        }
        return res;
    }

    public static int[] rotaIzquierdaArrayInt(int[] a, int n) {
        int len = a.length;
        int[] res = new int[len];
        for (int i = 0; i < len; i++) {
            res[i] = a[(i + n) % len];
        }
        return res;
    }

    public static void muestraArray(int[] a) {
        for (int num : a) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] array = generaArrayInt(10, 1, 50);

        System.out.print("Array generado: ");
        muestraArray(array);

        System.out.println("Mínimo: " + minimoArrayInt(array));
        System.out.println("Máximo: " + maximoArrayInt(array));
        System.out.printf("Media: %.2f%n", mediaArrayInt(array));

        int buscar = array[3];
        System.out.println("¿Está el " + buscar + " en el array? " + estaEnArrayInt(array, buscar));
        System.out.println("Posición del " + buscar + ": " + posicionEnArray(array, buscar));

        System.out.print("Array volteado: ");
        muestraArray(volteaArrayInt(array));

        System.out.print("Rotado 2 posiciones a la derecha: ");
        muestraArray(rotaDerechaArrayInt(array, 2));

        System.out.print("Rotado 2 posiciones a la izquierda: ");
        muestraArray(rotaIzquierdaArrayInt(array, 2));
    }
}