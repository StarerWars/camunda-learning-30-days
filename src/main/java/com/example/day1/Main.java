package com.example.day1;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        // Simulate Camunda variables
        Map<String, Object> variables = new HashMap<>();
        variables.put("customer", "Siva");
        variables.put("amount", 100);

        VariableProcessor processor = new VariableProcessor();
        Map<String, Object> result = processor.process(variables);

        System.out.println("Input Variables: " + variables);
        System.out.println("Output Variables: " + result);
    }
}