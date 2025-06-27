package ct.coverage;

import ct.model.ConditionRow;
import ct.model.TruthTable;

import java.util.List;

public interface CoverageStrategy {
    public List<ConditionRow> selectTestCases(TruthTable table);
}
