package main.java.coverage;

import main.java.model.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * EBÜ (Jede Bedingung mindestens einmal TRUE, einmal FALSE).
 */
public class SimpleCoverageStrategy implements CoverageStrategy {

    @Override
    public List<ConditionRow> selectTestCases(TruthTable table) {
        Map<String, ConditionRow> trueCase = new HashMap<>();
        Map<String, ConditionRow> falseCase = new HashMap<>();

        for (ConditionRow row : table.getRows()) {
            for (Map.Entry<String, Boolean> e : row.getConditions().entrySet()) {
                if (e.getValue())  trueCase.putIfAbsent(e.getKey(), row);
                else               falseCase.putIfAbsent(e.getKey(), row);
            }
        }
        return new ArrayList<>(trueCase.values()) {{
            addAll(falseCase.values());
        }}.stream().distinct().collect(Collectors.toList());
    }
}

