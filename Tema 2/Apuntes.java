import java.util.Scanner;
public class Apuntes {
    public static void main(String[] args) {
        int L = 0, x = 1;
        while (L < 10) {
            x += L;
            L++;
        }
        System.out.println("x = " + x);
    }
}