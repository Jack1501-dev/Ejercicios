public class Ejercicio12 {
    public static void main(String[] args) {
        int[][] matriz = new int[4][5];
        int[] sumaFilas = new int[4];
        int[] sumaColumnas = new int[5];
        int sumaTotal = 0;
 

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                matriz[i][j] = (int) (Math.random() * 101);
                sumaFilas[i] += matriz[i][j];
                sumaColumnas[j] += matriz[i][j];
                sumaTotal += matriz[i][j];
            }
        }
 

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.printf("%-8d", matriz[i][j]);
            }
            System.out.printf("| Suma fila %d: %d%n", i, sumaFilas[i]);
        }
 
        System.out.println("--------------------------------------------------");
        
        for (int j = 0; j < 5; j++) {
            System.out.printf("%-8d", sumaColumnas[j]);
        }
        System.out.printf("| TOTAL: %d%n", sumaTotal);
    }
}