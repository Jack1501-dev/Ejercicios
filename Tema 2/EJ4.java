import java.util.Scanner;

public class EJ4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce una frase: ");
        String frase = sc.nextLine().trim();

        int palabras = 0;
        if (!frase.isEmpty()) {
            palabras = frase.split("\\s+").length;
        }
        System.out.println("La frase tiene " + palabras + " palabras.");
    }
}