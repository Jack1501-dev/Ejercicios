import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        int[] numeros = new int[100];

        System.out.println("Array original:");
        for (int i = 0; i < 100; i++) {
            numeros[i] = (int) (Math.random() * 21);
            System.out.print(numeros[i] + " ");
        }
        System.out.println("\n");

        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el valor a buscar (0-20): ");
        int valor1 = sc.nextInt();
        System.out.print("Introduce el nuevo valor que lo reemplazará: ");
        int valor2 = sc.nextInt();

        System.out.println("\nArray modificado:");
        for (int i = 0; i < 100; i++) {
            if (numeros[i] == valor1) {
                numeros[i] = valor2;
                System.out.print("\"" + valor2 + "\" "); 
            } else {
                System.out.print(numeros[i] + " "); 
            }
        }
        System.out.println();

        sc.close();
    }
}
