package com.bridgelabz.generics;

/**
 * Store objects by identifier and retrieve them with their declared type.
 * Updating an existing identifier replaces its stored object.
 */
public class GenericRepository {
    // Demonstrate storing and retrieving one generic value.
    static final class Repository<ID, T> { private final java.util.Map<ID, T> values = new java.util.HashMap<>();
        // Store or replace the object associated with an identifier.
        void save(ID id, T value) { values.put(id, value); }
        // Find the stored object associated with an identifier.
        java.util.Optional<T> find(ID id) { return java.util.Optional.ofNullable(values.get(id)); }
        // Remove the object associated with an identifier.
        void delete(ID id) { values.remove(id); }
    }
    // Demonstrate saving a value and looking it up by its identifier.
    static java.util.Optional<String> sampleRepository() {
        Repository<Integer, String> repository = new Repository<>(); repository.save(7, "Bridge"); return repository.find(7);
    }

    // Run the generic repository example.
    public static void main(String[] args) { System.out.println(sampleRepository()); }
}
