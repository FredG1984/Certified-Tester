package main.java.coverage;

import main.java.model.*;
import org.junit.jupiter.api.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class MCDCCoverageStrategyTest {

    @Test
    void selectsPairsWithSingleDifferenceAndOutcomeChange() {
        TruthTable t = new TruthTable();
        t.addRow(new ConditionRow(Map.of("A", true,  "B", true),  true));
        t.addRow(new ConditionRow(Map.of("A", false, "B", true),  false));
        t.addRow(new ConditionRow(Map.of("A", true,  "B", false), true));
        t.addRow(new ConditionRow(Map.of("A", false, "B", false), false));

        var mcdc = new MCDCCoverageStrategy();
        List<ConditionRow> sel = mcdc.selectTestCases(t);

        assertEquals(4, sel.size(), "Alle 4 Zeilen decken MC/DC-Kriterien ab");
    }
}
