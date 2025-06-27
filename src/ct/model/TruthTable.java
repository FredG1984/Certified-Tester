package ct.model;

import ct.parser.ParseException;

import java.util.*;

/**
 * Repräsentiert eine Wahrheitstabelle mit Bedingungen und Ergebnissen.
 */
public class TruthTable {
    private final List<String> conditionNames;
    private final String resultName;
    private final List<ConditionRow> rows = new ArrayList<>();

    public TruthTable(List<String> conditionNames, String resultName) {
        this.conditionNames = new ArrayList<>(conditionNames);
        this.resultName = resultName;
    }

    public List<String> getConditionNames() { return Collections.unmodifiableList(conditionNames); }
    public String getResultName() { return resultName; }
    public List<ConditionRow> getRows() { return Collections.unmodifiableList(rows); }

    public void addRow(ConditionRow row) { rows.add(row); }

    /**
     * Überprüft, ob die Tabelle die korrekte Anzahl an Zeilen hat und keine Duplikate enthält.
     * @throws ParseException bei ungültiger Struktur
     */
    public void validate() throws ParseException {
        int n = conditionNames.size();
        int expected = 1 << n;
        int actual = rows.size();
        if (actual != expected) {
            throw new ParseException(
                    "Die Tabelle hat " + actual + " Zeilen, aber für n=" + n +
                            " Bedingungen werden " + expected + " Zeilen erwartet."
            );
        }
        Set<String> seen = new HashSet<>();
        for (ConditionRow row : rows) {
            // Nur die Bedingungen (Inputs) zählen für den Duplikat-Check
            String rowKey = row.getConditions().toString() + "|" + row.getResult();
            if (!seen.add(rowKey)) {
                throw new ParseException("Doppelte Zeile entdeckt: " + row);
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(conditionNames).append(" | ").append(resultName).append("\n");
        for (ConditionRow r : rows) sb.append(r).append("\n");
        return sb.toString();
    }
}
