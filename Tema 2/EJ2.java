import java.util.Scanner;

public class EJ2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la cadena: ");
        String cadena = sc.nextLine();
        System.out.print("Introduce la subcadena: ");
        String sub = sc.nextLine();

        if (cadena.startsWith(sub)) {
            System.out.println("La cadena comienza por \"" + sub + "\".");
        } else {
            System.out.println("La cadena NO comienza por \"" + sub + "\".");
        }
    }
}