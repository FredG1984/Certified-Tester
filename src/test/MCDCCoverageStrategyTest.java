
import ct.coverage.CoverageStrategy;
import ct.coverage.SimpleCoverageStrategy;
import ct.factory.ParserFactory;
import ct.parser.ParseException;
import ct.parser.TruthTableParser;
import org.junit.jupiter.api.*;

import ct.model.ConditionRow;
import ct.model.TruthTable;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;


class MCDCCoverageStrategyTest {

    @Test
    void testKeineDaten(){
        String filename = "ex13.md";
        Path file = Paths.get("resources", filename);

        // Coverage-Strategie wählen
        CoverageStrategy strategy = new SimpleCoverageStrategy(); // Oder new MCDCCoverageStrategy();
        assertThrows(ParseException.class, ()->{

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

        });
    }
    //
//    @Test
//    void selectsPairsWithSingleDifferenceAndOutcomeChange() {
//        TruthTable t = new TruthTable();
//        t.addRow(new ConditionRow(Map.of("A", true,  "B", true),  true));
//        t.addRow(new ConditionRow(Map.of("A", false, "B", true),  false));
//        t.addRow(new ConditionRow(Map.of("A", true,  "B", false), true));
//        t.addRow(new ConditionRow(Map.of("A", false, "B", false), false));
//
//        var mcdc = new SimpleCoverageStrategy();
//        List<ConditionRow> sel = mcdc.selectTestCases(t);
//
//        assertEquals(4, sel.size(), "Alle 4 Zeilen decken MC/DC-Kriterien ab");
//    }
    @Test
    void testFailsOnDuplicateRows() {
        Path file = Path.of("resources/test_sameRows.md");
        TruthTableParser parser = ParserFactory.getParser(file.toString());

        ParseException exception = assertThrows(ParseException.class, () -> {
            TruthTable table = parser.parse(file);
            table.validate(); // Should fail due to duplicate row(s)
        });

        assertTrue(exception.getMessage().toLowerCase().contains("doppelte zeile"),
                "Fehlermeldung sollte auf doppelte Zeile hinweisen: " + exception.getMessage());
    }


    @Test
    void testFailsOnTooFewRows() {
        Path file = Path.of("resources/test_lessRows.md");
        TruthTableParser parser = ParserFactory.getParser(file.toString());

        ParseException exception = assertThrows(ParseException.class, () -> {
            TruthTable table = parser.parse(file);
            table.validate(); // Should fail due to too few rows
        });

        assertTrue(exception.getMessage().toLowerCase().contains("zeilen erwartet"),
                "Fehlermeldung sollte auf fehlende Zeilenanzahl hinweisen: " + exception.getMessage());
    }

    @Test
    void testAllowsSymbolTand0() throws Exception {
        Path file = Path.of("resources/test_0andtAsValues.md");
        TruthTableParser parser = ParserFactory.getParser(file.toString());

        // Should not throw any exception
        TruthTable table = parser.parse(file);
        table.validate();

        // Optionally: check expected number of rows (2^n)
        int n = table.getConditionNames().size();
        int expectedRows = 1 << n;
        assertEquals(expectedRows, table.getRows().size(),
                "Die Tabelle sollte die erwartete Zeilenzahl haben.");

        // Optionally: check that 't' was interpreted as true
        boolean anyT = table.getRows().stream()
                .flatMap(row -> row.getConditions().values().stream())
                .anyMatch(Boolean.TRUE::equals);
        assertTrue(anyT, "Mindestens ein Wert sollte true sein.");
    }

}
