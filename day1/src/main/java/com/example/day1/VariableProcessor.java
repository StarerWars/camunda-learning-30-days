package com.example.day1;

import java.util.HashMap;
import java.util.Map;

public class VariableProcessor {

    public Map<String, Object> process(Map<String, Object> input) {
        Map<String, Object> output = new HashMap<>(input);

        // Add a new variable
        output.put("status", "processed");

        // Modify an existing variable if present
        if (output.containsKey("amount")) {
            Object amount = output.get("amount");
            if (amount instanceof Number) {
                output.put("amount", ((Number) amount).doubleValue() * 1.1); // add 10%
            }
        }

        return output;
    }
}