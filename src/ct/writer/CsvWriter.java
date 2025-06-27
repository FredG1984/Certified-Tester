// CsvWriter.java
package ct.writer;

import ct.model.ConditionRow;
import ct.model.TruthTable;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * Schreibt eine Wahrheitstabelle im CSV-Format.
 */
public class CsvWriter implements TruthTableWriter {

    @Override
    public void write(TruthTable table, Path outFile) throws IOException {
        if (table.getRows().isEmpty()) return;

        List<String> lines = new ArrayList<>();

        // Kopfzeile
        List<String> header = new ArrayList<>(table.getConditionNames());
        header.add(table.getResultName());
        lines.add(String.join(",", header));

        // Datenzeilen
        for (ConditionRow row : table.getRows()) {
            List<String> cells = new ArrayList<>();

            for (Boolean value : row.getConditions().values()) {
                cells.add(toCsvValue(value));
            }

            cells.add(toCsvValue(row.getResult()));
            lines.add(String.join(",", cells));
        }

        Files.write(outFile, lines);
    }

    private String toCsvValue(Boolean b) {
        if (b == null) return "d";         // Don't-care
        return b ? "1" : "0";
    }
}

