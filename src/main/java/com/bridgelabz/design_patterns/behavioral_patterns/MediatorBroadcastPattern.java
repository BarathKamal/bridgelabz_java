package com.bridgelabz.design_patterns.behavioral_patterns;

/**
 * Route a message through a mediator to every participant except its sender.
 * Return one recipient-to-message entry for each other participant.
 */
public class MediatorBroadcastPattern {
    // Route a message through a mediator to every participant except its sender.
    public static java.util.Map<String, String> broadcast(java.util.List<String> participants, String sender, String message) {
        java.util.Map<String, String> deliveries = new java.util.LinkedHashMap<>();
                for (String participant : participants) if (!participant.equals(sender)) deliveries.put(participant, sender + ": " + message);
                return deliveries;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(broadcast(java.util.List.of("Ana", "Bo", "Cal"), "Ana", "Meeting at noon"));
    }
}
