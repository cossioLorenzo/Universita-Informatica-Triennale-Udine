/**
 * MISSION: Eccezione lanciata quando la tessera di un utente non è valida
 */
public class TesseraNonValidaException extends Exception{
    
    public TesseraNonValidaException(String message) {
        super(message);
    }

}