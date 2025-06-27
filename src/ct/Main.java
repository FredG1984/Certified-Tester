package ct;



import ct.coverage.CoverageStrategy;
import ct.coverage.SimpleCoverageStrategy;
import ct.factory.ParserFactory;
import ct.model.ConditionRow;
import ct.model.TruthTable;
import ct.parser.ParseException;
import ct.parser.TruthTableParser;

import java.nio.file.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Datei aus resources wählen (z.B. ex3.md)
        String filename = args.length > 0 ? args[0] : "test_0andtAsValues.md";
        Path file = Paths.get("resources", filename);

        // Coverage-Strategie wählen
        CoverageStrategy strategy = new SimpleCoverageStrategy(); // Oder new MCDCCoverageStrategy();

        try {
            // Passenden Parser ermitteln und Datei parsen
            TruthTableParser parser = ParserFactory.getParser(file.toString());
            TruthTable table = parser.parse(file);
            ;
            table.validate();

            // Strategie anwenden
            List<ConditionRow> selected = strategy.selectTestCases(table);

            // Ergebnis ausgeben
            System.out.println("Selektierte Testfälle für " + filename + ":");
            for (ConditionRow row : selected) {
                System.out.println(row);
            }
        } catch (ParseException e) {
            System.err.println("Parsing-Fehler: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
