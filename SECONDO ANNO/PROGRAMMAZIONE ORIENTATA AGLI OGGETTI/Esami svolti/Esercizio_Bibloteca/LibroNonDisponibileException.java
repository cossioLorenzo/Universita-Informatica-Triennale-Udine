/**
 * MISSION: Eccezione lanciata quando libro non è disponibile
 */
public class LibroNonDisponibileException extends Exception{
    
    public LibroNonDisponibileException(String message) {
        super(message);
    }

}