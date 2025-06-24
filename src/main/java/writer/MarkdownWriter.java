// MarkdownWriter.java
package main.java.writer;

import main.java.model.TruthTable;
import main.java.model.ConditionRow;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class MarkdownWriter implements TruthTableWriter {

    @Override
    public void write(TruthTable table, Path outFile) throws IOException {
        if (table.getRows().isEmpty()) return;

        List<String> lines = new ArrayList<>();

        // Kopfzeile
        List<String> headerCells = new ArrayList<>(table.getConditionNames());
        headerCells.add("Result");
        lines.add("| " + String.join(" | ", headerCells) + " |");

        // Markdown-Trennzeile
        lines.add("|" + " --- |".repeat(headerCells.size()));

        // Datenzeilen
        for (ConditionRow row : table.getRows()) {
            List<String> cells = new ArrayList<>();
            row.getConditions().values().forEach(v -> cells.add(v ? "1" : "0"));
            cells.add(row.getResult() ? "1" : "0");
            lines.add("| " + String.join(" | ", cells) + " |");
        }
        Files.write(outFile, lines);
    }
}
