package ct.model;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class ConditionRow {


    private final Map<String, Boolean> conditions;
    private final boolean result;

    public ConditionRow(Map<String, Boolean> conditions, boolean result) {
        this.conditions = new LinkedHashMap<>(conditions);
        this.result = result;
    }

    public Map<String, Boolean> getConditions() {
        return Collections.unmodifiableMap(conditions);
    }

    public boolean getResult() {
        return result;
    }

    @Override
    public String toString() {
        return conditions + " => " + result;
    }
}

