package ct.coverage;

import ct.model.ConditionRow;
import ct.model.TruthTable;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Einfachbedingungsüberdeckung (EBÜ): Jede Bedingung muss einmal TRUE und einmal FALSE sein.
 */
public class SimpleCoverageStrategy implements CoverageStrategy {

    @Override
    public List<ConditionRow> selectTestCases(TruthTable table) {
        Map<String, ConditionRow> trueCase  = new LinkedHashMap<>();
        Map<String, ConditionRow> falseCase = new LinkedHashMap<>();

        for (ConditionRow row : table.getRows()) {
            for (Map.Entry<String, Boolean> entry : row.getConditions().entrySet()) {
                String var = entry.getKey();
                Boolean val = entry.getValue();
                if (val == null) continue; // don't-care wird ignoriert

                if (val && !trueCase.containsKey(var)) {
                    trueCase.put(var, row);
                } else if (!val && !falseCase.containsKey(var)) {
                    falseCase.put(var, row);
                }
            }
        }

        // Kombiniere alle selektierten Zeilen, ohne Duplikate
        return new ArrayList<>(trueCase.values()) {{
            addAll(falseCase.values());
        }}.stream().distinct().collect(Collectors.toList());
    }
}

