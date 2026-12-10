public class Ejercicio3 {
    public static void main(String[] args) {
        String[] palabras = { "casa", "coche", "perro", "cielo", "gato" };
        char letra = 'c';

        System.out.println("Strings que empiezan por '" + letra + "':");
        for (String palabra : palabras) {
            if (palabra.charAt(0) == letra) {
                System.out.println(palabra);
            }
        }
    }
}