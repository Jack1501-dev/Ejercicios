public class Ejercicio9 {
    public static void main(String[] args) {
        int[] original = new int[20];
        int[] resultado = new int[20];
 
        System.out.print("Array original: ");
        for (int i = 0; i < original.length; i++) {
            original[i] = (int) (Math.random() * 101);
            System.out.print(original[i] + " ");
        }
        System.out.println();
 
        int pos = 0;
  
        for (int i = 0; i < original.length; i++) {
            if (original[i] % 2 == 0) {
                resultado[pos++] = original[i];
            }
        }
        
        for (int i = 0; i < original.length; i++) {
            if (original[i] % 2 != 0) {
                resultado[pos++] = original[i];
            }
        }
 
        System.out.print("Array reordenado (Pares e Impares): ");
        for (int num : resultado) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
