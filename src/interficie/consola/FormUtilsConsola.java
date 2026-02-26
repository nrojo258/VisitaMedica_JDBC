package interficie.consola;

import java.util.Scanner;

public class FormUtilsConsola {
    private static Scanner scanner = new Scanner(System.in);

    public static void mostrarMissatge(String missatge) {
        System.out.println(missatge);
    }

    public static void mostrarError(String missatge) {
        System.err.println(missatge);
    }
    
    public static int getEnter(String missatge) {
        boolean ok = false;
        int result = 0;
        while (!ok) {
            try {
                System.out.println(missatge);
                result = scanner.nextInt();
                scanner.nextLine(); 
                ok = true;
            } catch (Exception ex) {
                ok = false;
                System.err.println("Dada no vàlida");
                scanner.nextLine(); 
            }
        }
        return result;
    }
    
    public static String getCadena(String missatge) {
        System.out.println(missatge);
        return scanner.nextLine();
    }
}