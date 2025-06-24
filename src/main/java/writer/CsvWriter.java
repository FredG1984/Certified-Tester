// CsvWriter.java
package main.java.writer;

import main.java.model.TruthTable;
import main.java.model.ConditionRow;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class CsvWriter implements TruthTableWriter {

    @Override
    public void write(TruthTable table, Path outFile) throws IOException {
        if (table.getRows().isEmpty()) return;

        List<String> lines = new ArrayList<>();

        // Kopf
        String header = String.join(",", table.getConditionNames()) + ",Result";
        lines.add(header);

        // Daten
        for (ConditionRow row : table.getRows()) {
            List<String> cells = new ArrayList<>();
            row.getConditions().values().forEach(v -> cells.add(v ? "1" : "0"));
            cells.add(row.getResult() ? "1" : "0");
            lines.add(String.join(",", cells));
        }
        Files.write(outFile, lines);
    }
}

