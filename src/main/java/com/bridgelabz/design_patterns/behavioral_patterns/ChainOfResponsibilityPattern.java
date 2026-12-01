package com.bridgelabz.design_patterns.behavioral_patterns;

/**
 * Run a request through a sequence of validation handlers.
 * Stop at the first handler that rejects the request.
 */
public class ChainOfResponsibilityPattern {
    // Run a request through a sequence of validation handlers.
    public static boolean process(String request, java.util.List<java.util.function.Predicate<String>> handlers) {
        for (java.util.function.Predicate<String> handler : handlers) if (!handler.test(request)) return false;
                return true;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(process("order-42", java.util.List.of(value -> !value.isBlank(), value -> value.startsWith("order-"))));
    }
}
