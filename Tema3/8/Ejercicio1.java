public class Ejercicio1{

    public static String convierteEnPalotes(int n) {
        String s = String.valueOf(n);
        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
           
            int digito = s.charAt(i) - '0';

           
            for (int j = 0; j < digito; j++) {
                resultado.append("|");
            }
            
            if (i < s.length() - 1) {
                resultado.append("-");
            }
        }
        return resultado.toString();
    }

    public static void main(String[] args) {
        int numero = 470213;
        System.out.println("Número decimal: " + numero);
        System.out.println("En palotes: " + convierteEnPalotes(numero));
    }
}