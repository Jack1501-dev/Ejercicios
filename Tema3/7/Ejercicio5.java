import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[10];
        int sumaPositivos = 0, cantidadPositivos = 0;
        int sumaNegativos = 0, cantidadNegativos = 0;

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Introduce el número " + (i + 1) + ": ");
            numeros[i] = teclado.nextInt();

            if (numeros[i] > 0) {
                sumaPositivos += numeros[i];
                cantidadPositivos++;
            } else if (numeros[i] < 0) {
                sumaNegativos += numeros[i];
                cantidadNegativos++;
            }
        }

        if (cantidadPositivos > 0) {
            System.out.println("Media de los positivos: " + (double) sumaPositivos / cantidadPositivos);
        } else {
            System.out.println("No hay números positivos.");
        }

        if (cantidadNegativos > 0) {
            System.out.println("Media de los negativos: " + (double) sumaNegativos / cantidadNegativos);
        } else {
            System.out.println("No hay números negativos.");
        }

        teclado.close();
    }
}