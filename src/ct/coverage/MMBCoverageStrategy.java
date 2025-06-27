package ct.coverage;

import ct.model.ConditionRow;
import ct.model.TruthTable;

import java.util.*;

public class MMBCoverageStrategy implements CoverageStrategy {
    @Override
    public List<ConditionRow> selectTestCases(TruthTable table) {
        Set<Map<String, Boolean>> uniqueConditions = new HashSet<>();
        List<ConditionRow> selected = new ArrayList<>();
        for (ConditionRow row : table.getRows()) {
            if (uniqueConditions.add(row.getConditions())) {
                selected.add(row);
            }
        }
        return selected;
    }
}