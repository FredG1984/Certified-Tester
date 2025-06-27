package ct.model;

import java.util.*;

/**
 * Repräsentiert eine Wahrheitstabelle mit Bedingungen und Ergebnissen.
 */
public class TruthTable {

    private final List<String> conditionNames;
    private final String resultName;
    private final List<ConditionRow> rows;

    public TruthTable(List<String> conditionNames, String resultName) {
        this.conditionNames = new ArrayList<>(conditionNames);
        this.resultName = resultName;
        this.rows = new ArrayList<>();
    }

    // Optional: leerer Konstruktor für Tests
    public TruthTable() {
        this.conditionNames = new ArrayList<>();
        this.resultName = "Result";
        this.rows = new ArrayList<>();
    }

    public void addRow(ConditionRow row) {
        rows.add(row);
    }

    public List<ConditionRow> getRows() {
        return rows;
    }

    public List<String> getConditionNames() {
        return conditionNames;
    }

    public String getResultName() {
        return resultName;
    }

    @Override
    public String toString() {
        return "TruthTable{" +
                "conditions=" + conditionNames +
                ", result='" + resultName + '\'' +
                ", rows=" + rows +
                '}';
    }
}
