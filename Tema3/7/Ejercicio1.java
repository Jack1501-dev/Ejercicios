public class Ejercicio1 {
    public static void main(String[] args) {
        int[] numeros = { 3, 5, 3, 7, 3 };
        int buscado = 3;
        int apariciones = 0;

        for (int numero : numeros) {
            if (numero == buscado) {
                apariciones++;
            }
        }

        System.out.println("El número " + buscado + " aparece " + apariciones + " veces.");
    }
}