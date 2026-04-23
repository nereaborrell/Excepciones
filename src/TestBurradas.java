import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Progrma para leer frases y avisar si dice palabrotas
 * * @author Daniela
 */
public class TestBurradas {
    /**
     * Lista negra de palabras no permitidas.
     */
    static ArrayList<String> tpalabros = new ArrayList<>(Arrays.asList("caca", "culo", "pedo", "pis"));

    /**
     * Método principal que controla el bucle y los errores
     */
    public static void main(String argv[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce tus mensajes, o pulsa . Para terminar:");

        String linea = ""; 

        // El bucle se repite mientras no escribamos un punto
        while (!linea.equals(".")) {
            try {
                // Llamamos al método para que lea la frase
                linea = leerLineaOK(sc); 
                
                // Si el método no saltó por una excepción y no es el punto, damos el OK
                if (!linea.equals(".")) {
                    System.out.println("OK");
                }
            } 
            catch (BurradasNOException e) {
                // Si el método lanzó la excepción, el programa viene aquí:
                System.out.println(e.getMessage() + ". Palabra detectada: " + e.palabraFea);
            }
        }
        
        System.out.println("Fin de programa.");
        sc.close();
    }

    /**
     * Lee el texto y comprueba si hay palabras prohibidas.
     * @param sc El escáner para leer la consola.
     * @return El texto leído si es correcto.
     * @throws BurradasNOException Si encuentra una palabra de la lista negra.
     */
    public static String leerLineaOK(Scanner sc) throws BurradasNOException {
        String texto = sc.nextLine();
        
        // Si el usuario quiere salir, devolvemos el punto y terminamos
        if (texto.equals(".")) {
            return ".";
        }

        // Revisamos cada palabra de nuestra lista negra
        for (String prohibida : tpalabros) {
            // Si el texto contiene la palabra prohibida (en minúsculas)
            if (texto.toLowerCase().contains(prohibida)) {
                // Lanzamos la alarma y le pasamos la palabra que hemos encontrado
                throw new BurradasNOException(prohibida);
            }
        }
        
        // Si llegamos aquí es que no había palabras feas
        return texto;
    }
}
