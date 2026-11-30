/**
 * Partition people into adults and minors based on age.
 * Demonstrates a reusable streamapi solution.
 */
package com.bridgelabz.streamapi;

public class PartitionAdults {
    static record Person(String name, int age) {}
    // Partition people into adults and minors based on age.
    static java.util.Map<Boolean, java.util.List<Person>> partition(java.util.List<Person> people) {
        return people.stream().collect(java.util.stream.Collectors.partitioningBy(person -> person.age() >= 18));
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(partition(java.util.List.of(new Person("A", 17), new Person("B", 22))));
    }
}
