public class Ej1 {
    public static void main(String[] args) {

        // Tipos primitivos de la tabla
        byte a = 1;
        int b = 100;
        float c = 28.9f;
        double d = 271.8;
        char e = 'M';

        // BLOQUE 1: primitivos -> wrappers
        System.out.println("=== Primitivos a Wrappers ===");
        Byte aW = Byte.valueOf(a);
        Integer bW = Integer.valueOf(b);
        Float cW = Float.valueOf(c);
        Double dW = Double.valueOf(d);
        Character eW = Character.valueOf(e);

        System.out.println("Byte: " + aW);
        System.out.println("Integer: " + bW);
        System.out.println("Float: " + cW);
        System.out.println("Double: " + dW);
        System.out.println("Character: " + eW);

        // BLOQUE 2: wrappers -> primitivos
        System.out.println("\n=== Wrappers a Primitivos ===");
        byte a2 = aW.byteValue();
        int b2 = bW.intValue();
        float c2 = cW.floatValue();
        double d2 = dW.doubleValue();
        char e2 = eW.charValue();

        System.out.println("byte: " + a2);
        System.out.println("int: " + b2);
        System.out.println("float: " + c2);
        System.out.println("double: " + d2);
        System.out.println("char: " + e2);

        // BLOQUE 3: evaluación de la variable e
        System.out.println("\n=== Evaluación de la variable e ===");
        System.out.println("¿Es mayúscula? " + Character.isUpperCase(e));
        System.out.println("¿Es minúscula? " + Character.isLowerCase(e));
        System.out.println("¿Es una letra? " + Character.isLetter(e));
        System.out.println("¿Es un dígito? " + Character.isDigit(e));
        System.out.println("En minúscula: " + Character.toLowerCase(e));
    }
}