package ct.parser;

import java.io.IOException;
import java.nio.file.Path;
import ct.model.TruthTable;

/**
 * Interface für Parser von Wahrheitstabellen-Dateien.
 */
public interface TruthTableParser {

    /**
     * Parst die gegebene Datei und gibt eine Liste von TruthTable-Objekten zurück.
     *
     * @param file Die Datei, die geparst werden soll
     * @return Eine Liste von TruthTable-Objekten
     * @throws ParseException falls ein Parsingfehler auftritt
     * @throws IOException falls ein Datei-IO-Fehler auftritt
     */
    //List<TruthTable> parse(File file) throws ParseException, IOException;
     TruthTable parse(Path file) throws IOException, ParseException;

}
