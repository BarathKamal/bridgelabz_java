/**
 * Read a city from an optional customer with an optional address.
 * Demonstrates a reusable optionals solution.
 */
package com.bridgelabz.optionals;

public class OptionalFlatMapAddress {
    static record Address(String city) {}
        static record Customer(java.util.Optional<Address> address) {}
    // Read a city from an optional customer with an optional address.
    static java.util.Optional<String> city(java.util.Optional<Customer> customer) {
        return customer.flatMap(Customer::address).map(Address::city).filter(value -> !value.isBlank());
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(city(java.util.Optional.of(new Customer(java.util.Optional.of(new Address("Pune"))))));
    }
}
