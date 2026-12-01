package com.bridgelabz.design_patterns.behavioral_patterns;

/**
 * Move a workflow to its next state based on an event.
 * Return the unchanged state for an unsupported transition.
 */
public class WorkflowStatePattern {
    // Move a workflow to its next state based on an event.
    public static String nextState(String current, String event) {
        return switch (current + ":" + event) { case "NEW:submit" -> "PENDING"; case "PENDING:approve" -> "APPROVED"; case "PENDING:reject" -> "REJECTED"; case "APPROVED:archive", "REJECTED:archive" -> "ARCHIVED"; default -> current; };
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(nextState("PENDING", "approve"));
    }
}
