package ct.parser;

public class ParseException extends Exception {

    /**
     * Erstellt eine neue ParseException mit einer Fehlermeldung.
     *
     * @param message Beschreibung des Fehlers
     */
    public ParseException(String message) {
        super(message);
    }

    /**
     * Erstellt eine neue ParseException mit Fehlermeldung und Ursache.
     *
     * @param message Beschreibung des Fehlers
     * @param cause   Die ursprüngliche Ausnahme
     */
    public ParseException(String message, Throwable cause) {
        super(message, cause);
    }
}
