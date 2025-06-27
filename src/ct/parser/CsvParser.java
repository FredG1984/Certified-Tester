package ct.parser;

import ct.model.ConditionRow;
import ct.model.TruthTable;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * Parser für CSV-Dateien mit Wahrheitstabellen.
 */
public class CsvParser implements TruthTableParser {

    private static final Set<String> TRUE  = Set.of("1", "t", "true");
    private static final Set<String> FALSE = Set.of("0", "f", "false");
    private static final Set<String> DC    = Set.of("-", "x", "d");

    @Override
    public TruthTable parse(Path file) throws IOException, ParseException {
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String headerLine = nextValidLine(reader);
            if (headerLine == null) throw new ParseException("Datei enthält keine Kopfzeile.");

            List<String> headers = parseLine(headerLine);
            if (headers.size() < 2)
                throw new ParseException("Zu wenige Spalten in der Kopfzeile.");

            List<String> conditionNames = headers.subList(0, headers.size() - 1);
            String resultName = headers.get(headers.size() - 1);
            TruthTable table = new TruthTable(conditionNames, resultName);

            String line;
            int lineNum = 1;
            while ((line = reader.readLine()) != null) {
                lineNum++;
                if (line.strip().isEmpty()) continue;

                List<String> cells = parseLine(line);
                if (cells.size() != headers.size())
                    throw new ParseException("Zeile " + lineNum + ": Erwartet " +
                            headers.size() + " Spalten, gefunden: " + cells.size());

                Map<String, Boolean> conds = new LinkedHashMap<>();
                for (int i = 0; i < conditionNames.size(); i++) {
                    conds.put(conditionNames.get(i),
                            toBool(cells.get(i), lineNum, i + 1));
                }

                Boolean result = toBool(cells.get(cells.size() - 1), lineNum, headers.size());
                table.addRow(new ConditionRow(conds, result));
            }

            return table;
        }
    }

    private String nextValidLine(BufferedReader r) throws IOException {
        String line;
        while ((line = r.readLine()) != null) {
            if (!line.strip().isEmpty()) return line;
        }
        return null;
    }

    private List<String> parseLine(String line) {
        return Arrays.stream(line.split(","))
                .map(String::trim)
                .toList();
    }

    private Boolean toBool(String token, int row, int col) throws ParseException {
        String t = token.toLowerCase(Locale.ROOT);
        if (TRUE.contains(t))  return Boolean.TRUE;
        if (FALSE.contains(t)) return Boolean.FALSE;
        if (DC.contains(t))    return null; // don't-care
        throw new ParseException("Ungültiges Symbol '" + token +
                "' in Zeile " + row + ", Spalte " + col);
    }
}
