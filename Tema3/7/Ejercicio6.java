import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Número de alumnos: ");
        int numeroAlumnos = teclado.nextInt();

        double[] notas = new double[numeroAlumnos];
        double suma = 0;

        for (int i = 0; i < numeroAlumnos; i++) {
            System.out.print("Nota del alumno " + (i + 1) + ": ");
            notas[i] = teclado.nextDouble();
            suma += notas[i];
        }

        double media = suma / numeroAlumnos;
        System.out.println("Nota media del grupo: " + media);

        System.out.println("Alumnos con nota superior a la media:");
        for (int i = 0; i < numeroAlumnos; i++) {
            if (notas[i] > media) {
                System.out.println("Alumno " + (i + 1) + ": " + notas[i]);
            }
        }

        teclado.close();
    }
}