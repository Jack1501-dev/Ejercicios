import java.util.Scanner;

public class EJ3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la cadena: ");
        String cadena = sc.nextLine();

        String texto;
        do {
            System.out.print("Introduce el carácter: ");
            texto = sc.nextLine();
            if (texto.length() != 1) {
                System.out.println("Error: debes introducir exactamente un carácter.");
            }
        } while (texto.length() != 1);
        char c = texto.charAt(0);

        int contador = 0;
        for (int i = 0; i < cadena.length(); i++) {
            if (cadena.charAt(i) == c) {
                contador++;
            }
        }
        System.out.println("El carácter '" + c + "' aparece " + contador + " veces.");
    }
}