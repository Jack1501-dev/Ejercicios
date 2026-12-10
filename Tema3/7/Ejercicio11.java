public class Ejercicio11 {
    public static void main(String[] args) {
        Integer[][] num = new Integer[3][6];

        num[0][0] = 0;
        num[0][1] = 30;
        num[0][2] = 2;
        num[0][3] = null;
        num[0][4] = null;
        num[0][5] = 5;

        num[1][0] = 75;
        num[1][1] = null;
        num[1][2] = null;
        num[1][3]= null;
        num[1][4] = 0;
        num[1][5] = null;

        num[2][0] = null;
        num[2][1] = null;
        num[2][2] = -2;
        num[2][3] = 9;
        num[2][4] = null;
        num[2][5] = 11;

        System.out.printf("%-12s", "Array num");
        for (int j = 0; j < 6; j++) {
            System.out.printf("%-12s", "Columna " + j);
        }
        System.out.println();

        for (int i = 0; i < 3; i++) {
            System.out.printf("%-12s", "Fila " + i);
            for (int j = 0; j < 6; j++) {
                System.out.printf("%-12d", num[i][j]);
            }
            System.out.println();
        }
    }
}