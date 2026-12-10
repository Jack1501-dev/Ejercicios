public class Ejercicio2 {
    public static void main(String[] args) {
        String[] palabras = { "sol", "ordenar", "Abellanas", "teclado", "Calicasas" };
        String masLarga = palabras[0];

        for (String palabra : palabras) {
            if (palabra.length() > masLarga.length()) {
                masLarga = palabra;
            }
        }

        System.out.println("El String más largo es: " + masLarga);
    }
}