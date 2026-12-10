public class Ejercicio13 {
    public static void main(String[] args) {
        String[] paises = {"España", "Rusia", "Japón", "Australia"};
        int[][] estaturas = new int[4][10];
 

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 10; j++) {
                estaturas[i][j] = 140 + (int) (Math.random() * 71);
            }
        }
 
        System.out.printf("%-12s %-42s | %-4s %-4s %-4s%n", "", "", "MED", "MIN", "MAX");
 
        for (int i = 0; i < 4; i++) {
            int suma = 0;
            int min = estaturas[i][0];
            int max = estaturas[i][0];
 
            System.out.printf("%-10s: ", paises[i]);
            for (int j = 0; j < 10; j++) {
                int val = estaturas[i][j];
                System.out.print(val + " ");
                suma += val;
                if (val < min) min = val;
                if (val > max) max = val;
            }
 
            int media = suma / 10;
            System.out.printf("| %-4d %-4d %-4d%n", media, min, max);
        }
    }
}