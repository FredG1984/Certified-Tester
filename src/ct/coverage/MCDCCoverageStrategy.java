package ct.coverage;

import ct.model.ConditionRow;
import ct.model.TruthTable;

import java.util.*;
import java.util.stream.Collectors;

public class MCDCCoverageStrategy implements CoverageStrategy {
    @Override
    public List<ConditionRow> selectTestCases(TruthTable table) {
        List<String> conditions = table.getConditionNames();
        List<ConditionRow> rows = table.getRows();
        List<ConditionRow> selected = new ArrayList<>();
        for (String cond : conditions) {
            for (int i = 0; i < rows.size(); i++) {
                ConditionRow row1 = rows.get(i);
                for (int j = i + 1; j < rows.size(); j++) {
                    ConditionRow row2 = rows.get(j);
                    if (!row1.getConditions().keySet().equals(row2.getConditions().keySet())) continue;
                    if (row1.getResult() != row2.getResult() && differsOnlyIn(row1.getConditions(), row2.getConditions(), cond)) {
                        selected.add(row1);
                        selected.add(row2);
                        break;
                    }
                }
            }
        }
        return selected.stream().distinct().collect(Collectors.toList());
    }

    private boolean differsOnlyIn(Map<String, Boolean> a, Map<String, Boolean> b, String key) {
        for (String k : a.keySet()) {
            if (k.equals(key)) {
                if (Objects.equals(a.get(k), b.get(k))) return false;
            } else {
                if (!Objects.equals(a.get(k), b.get(k))) return false;
            }
        }
        return true;
    }
}