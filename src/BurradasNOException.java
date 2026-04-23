/**
 * Clase que define nuestra propia alarma (Excepción).
 * Se activa cuando el usuario escribe una palabra prohibida.
 * * @author Daniela
 */
public class BurradasNOException extends Exception {
    // Aquí guardamos la palabra que causó el error
    String palabraFea;

    /**
     * Constructor para crear la excepción.
     * @param p La palabra prohibida detectada.
     */
    public BurradasNOException(String p) {
        // Guardamos el mensaje general en el padre (super)
        super("Error no se permite lenguaje obsceno");
        // Guardamos la palabra específica en nuestra variable
        this.palabraFea = p;
    }
}
