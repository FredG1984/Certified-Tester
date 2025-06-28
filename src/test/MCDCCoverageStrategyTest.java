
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
    void testNoData(){
        String filename = "ex13.md";
        Path file = Paths.get("resources", filename);

        ParseException exception = assertThrows(ParseException.class, ()->{
            // Passenden Parser ermitteln und Datei parsen
            TruthTableParser parser = ParserFactory.getParser(file.toString());
            TruthTable table = parser.parse(file);
            table.validate();

        },"Fehler: Versuch mit Daten zuarbeiten die nicht existieren");

        assertTrue(exception.getMessage().contains("keine Datenzeilen"),
                "Fehlermeldung sollte hinweisen auf: " + exception.getMessage());
    }

    @Test
    void testInvalidData(){
        String filename = "ex10.md";
        Path file = Paths.get("resources", filename);

        ParseException exception = assertThrows(ParseException.class, ()->{

            // Passenden Parser ermitteln und Datei parsen
            TruthTableParser parser = ParserFactory.getParser(file.toString());
            TruthTable table = parser.parse(file);
            table.validate();

        },"Fehler: Versuch mit ungültigen Daten zuarbeiten");
        assertTrue(exception.getMessage().contains("Ungültiges Zeichen"),
                "Fehlermeldung sollte hinweisen auf: " + exception.getMessage());
    }

    @Test
    void testUncompleteTable1() {
        Path file = Path.of("resources/ex8.md");
        TruthTableParser parser = ParserFactory.getParser(file.toString());

        ParseException exception = assertThrows(ParseException.class, () -> {
            TruthTable table = parser.parse(file);
            table.validate(); // Should fail due to duplicate row(s)
        },"Fehler versucht mit unvollständige Tabelle zu arbeiten");

        assertTrue(exception.getMessage().contains(" Spaltenanzahl 0"),
                "Fehlermeldung sollte hinweisen auf: " + exception.getMessage());
    }

    @Test
    void testUncompleteTable2() {
        Path file = Path.of("resources/ex14.md");
        TruthTableParser parser = ParserFactory.getParser(file.toString());

        ParseException exception = assertThrows(ParseException.class, () -> {
            TruthTable table = parser.parse(file);
            table.validate(); // Should fail due to duplicate row(s)
        },"Fehler versucht mit unvollständige Tabelle zu arbeiten");

        assertTrue(exception.getMessage().contains("Spaltenanzahl 3"),
                "Fehlermeldung sollte hinweisen auf: " + exception.getMessage());
    }

    @Test
    void testUncompleteTable3() {
        Path file = Path.of("resources/ex16.md");
        TruthTableParser parser = ParserFactory.getParser(file.toString());

        ParseException exception = assertThrows(ParseException.class, () -> {
            TruthTable table = parser.parse(file);
            table.validate(); // Should fail due to duplicate row(s)
        },"Fehler versucht mit unvollständige Tabelle zu arbeiten");

        assertTrue(exception.getMessage().contains("Spaltenanzahl 1"),
                "Fehlermeldung sollte hinweisen auf: " + exception.getMessage());
    }

    @Test
    void testDublicateRowOnLable1() {
        Path file = Path.of("resources/ex17.md");
        TruthTableParser parser = ParserFactory.getParser(file.toString());

        ParseException exception = assertThrows(ParseException.class, () -> {
            TruthTable table = parser.parse(file);
            table.validate(); // Should fail due to duplicate row(s)
        },"Fehler versucht mit falsche Label zu arbeiten");

        assertTrue(exception.getMessage().contains("Doppelte Zeile"),
                "Fehlermeldung sollte hinweisen auf: " + exception.getMessage());
    }

    @Test
    void testDublicateRowOnLable2() {
        Path file = Path.of("resources/ex18.md");
        TruthTableParser parser = ParserFactory.getParser(file.toString());

        ParseException exception = assertThrows(ParseException.class, () -> {
            TruthTable table = parser.parse(file);
            table.validate(); // Should fail due to duplicate row(s)
        },"Fehler versucht mit falsche Label zu arbeiten");

        assertTrue(exception.getMessage().contains("Doppelte Zeile"),
                "Fehlermeldung sollte hinweisen auf: " + exception.getMessage());
    }



    @Test
    void testFailsOnDuplicateRowsInMiddle() {
        Path file = Path.of("resources/ex12.md");
        TruthTableParser parser = ParserFactory.getParser(file.toString());

        ParseException exception = assertThrows(ParseException.class, () -> {
            TruthTable table = parser.parse(file);
            table.validate(); // Should fail due to duplicate row(s)
        });
        System.out.println("Check Message:"+exception.getMessage());
        assertTrue(exception.getMessage().toLowerCase().contains("doppelte zeile"),
                "Fehlermeldung sollte hinweisen auf: " + exception.getMessage());
    }

    @Test
    void testFailsOnDuplicateRowsOnTheEnd() {
        Path file = Path.of("resources/ex11.md");
        TruthTableParser parser = ParserFactory.getParser(file.toString());

        ParseException exception = assertThrows(ParseException.class, () -> {
            TruthTable table = parser.parse(file);
            table.validate(); // Should fail due to duplicate row(s)
        });

        assertTrue(exception.getMessage().toLowerCase().contains("doppelte zeile"),
                "Fehlermeldung sollte hinweisen auf: " + exception.getMessage());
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
                "Fehlermeldung sollte hinweisen auf: " + exception.getMessage());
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
                "Fehlermeldung sollte hinweisen auf: " + exception.getMessage());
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
