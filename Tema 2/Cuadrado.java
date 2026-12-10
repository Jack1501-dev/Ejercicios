import java.util.Scanner;

public class Cuadrado {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nombre;
        int n;

        System.out.print("Introduzca un número entero: ");
        n = entrada.nextInt();
        entrada.nextLine();

        System.out.println("El cuadrado es: " + Math.pow(n, 2));

        System.out.print("Introduzca su nombre: ");
        nombre = entrada.nextLine();

        System.out.println("Hola " + nombre + "!!");
    }
}