package com.bridgelabz.java_keywords.practice_problems;

/**
 * Assign each created job a unique increasing sequence number.
 * Use a static counter shared by every job instance.
 */
public class StaticSequenceNumber {
    private static long nextId = 1;
    private final long id;
    // Assign the next shared sequence number to a new job.
    public StaticSequenceNumber() { id = nextId++; }
    // Return the sequence number assigned to this job.
    public long id() { return id; }
    // Demonstrate that sequence values increase across instances.
    public static void main(String[] args) { System.out.println(new StaticSequenceNumber().id() + ", " + new StaticSequenceNumber().id()); }
}
