public class Ej1Resuelto {
    public static void main(String[] args) {
    byte a = 10;
        short b = 200;
        int c = 3000;
        long d = 400000L;
        char e = 'G';
        float f = 5.5f;
        double g = 6.75;
        boolean h = true;
 
        // ---------------------------------------------------------
        // BLOQUE 1: primitivos -> wrappers (boxing) e impresión
        // ---------------------------------------------------------
        System.out.println("=== Primitivos a Wrappers ===");
 
        Byte wa = Byte.valueOf(a);
        Short wb = Short.valueOf(b);
        Integer wc = Integer.valueOf(c);
        Long wd = Long.valueOf(d);
        Character we = Character.valueOf(e);
        Float wf = Float.valueOf(f);
        Double wg = Double.valueOf(g);
        Boolean wh = Boolean.valueOf(h);
 
        System.out.println("Byte:      " + wa);
        System.out.println("Short:     " + wb);
        System.out.println("Integer:   " + wc);
        System.out.println("Long:      " + wd);
        System.out.println("Character: " + we);
        System.out.println("Float:     " + wf);
        System.out.println("Double:    " + wg);
        System.out.println("Boolean:   " + wh);
 
        // ---------------------------------------------------------
        // BLOQUE 2: wrappers -> primitivos (unboxing) e impresión
        // ---------------------------------------------------------
        System.out.println("\n=== Wrappers a Primitivos ===");
 
        byte pa = wa.byteValue();
        short pb = wb.shortValue();
        int pc = wc.intValue();
        long pd = wd.longValue();
        char pe = we.charValue();
        float pf = wf.floatValue();
        double pg = wg.doubleValue();
        boolean ph = wh.booleanValue();
 
        System.out.println("byte:    " + pa);
        System.out.println("short:   " + pb);
        System.out.println("int:     " + pc);
        System.out.println("long:    " + pd);
        System.out.println("char:    " + pe);
        System.out.println("float:   " + pf);
        System.out.println("double:  " + pg);
        System.out.println("boolean: " + ph);
 
        // ---------------------------------------------------------
        // BLOQUE 3: evaluación del carácter e
        // ---------------------------------------------------------
        System.out.println("\n=== Evaluación del carácter '" + e + "' ===");
 
        System.out.println("¿Está en mayúscula? " + Character.isUpperCase(e));
        System.out.println("¿Está en minúscula? " + Character.isLowerCase(e));
        System.out.println("¿Es una letra?      " + Character.isLetter(e));
        System.out.println("¿Es un dígito?      " + Character.isDigit(e));
        System.out.println("En minúscula:       " + Character.toLowerCase(e));
    }
    
}