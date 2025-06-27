package ct.parser;
import java.io.IOException;
import ct.model.ConditionRow;
import ct.model.TruthTable;
import java.nio.file.*;
import java.util.*;

public class MarkdownParser implements TruthTableParser {

    private static final Set<String> TRUE  = Set.of("1","t","true");
    private static final Set<String> FALSE = Set.of("0","f","false");
    private static final Set<String> DC    = Set.of("-","x","d");   // don't‑care

    @Override
    public TruthTable parse(Path file) throws IOException, ParseException {
        List<String> lines = Files.readAllLines(file).stream()
                .map(String::trim)
                .filter(l -> !l.isBlank())
                .toList();
        if (lines.size() < 3) throw new ParseException("Datei enthält keine Datenzeilen.");

        List<String> header = split(lines.get(0));
        int cols = header.size();
        TruthTable table = new TruthTable(header.subList(0, cols-1), header.get(cols-1));

        for (int i = 2; i < lines.size(); i++) {                // ab Zeile 3 beginnen die Daten
            List<String> cells = split(lines.get(i));
            if (cells.size() != cols)
                throw new ParseException("Zeile "+(i-1)+": "+
                        "Spaltenanzahl "+cells.size()+" statt "+cols);

            Map<String, Boolean> conds = new LinkedHashMap<>();
            for (int c = 0; c < cols-1; c++)
                conds.put(header.get(c), toBool(cells.get(c), i, c));

            Boolean res = toBool(cells.get(cols-1), i, cols-1);
            table.addRow(new ConditionRow(conds, res));         // res kann null = don't‑care sein
        }
        return table;
    }

    private List<String> split(String line) {
        return Arrays.stream(line.split("\\|"))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }

    private Boolean toBool(String tok, int row, int col) throws ParseException {
        String t = tok.toLowerCase(Locale.ROOT);
        if (TRUE.contains(t))  return Boolean.TRUE;
        if (FALSE.contains(t)) return Boolean.FALSE;
        if (DC.contains(t))    return null;            // Don't‑care → null
        throw new ParseException("Ungültiges Zeichen '"+tok+"' (Zeile "+(row-1)+", Spalte "+(col+1)+")");
    }

}
