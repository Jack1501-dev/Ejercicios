public class Ejercicio2 {

    public static String convierteEnPalabras(int n) {
        String[] nombres = {"cero", "uno", "dos", "tres", "cuatro", "cinco", "seis", "siete",
                "ocho", "nueve"};
        String s = String.valueOf(n);
        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            int digito = s.charAt(i) - '0';
            resultado.append(nombres[digito]);

            if (i < s.length() - 1) {
                resultado.append(", ");
            }
        }
        return resultado.toString();
    }

    public static void main(String[] args) {
        int numero = 470213;
        System.out.println("Número decimal: " + numero);
        System.out.println("En palabras: " + convierteEnPalabras(numero));
    }
}