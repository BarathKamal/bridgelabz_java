package com.bridgelabz.java_classes_and_objects.level_2;

/**
 * Collect movie ratings and calculate their average.
 * Accept integer ratings from one through five.
 */
public class MovieReviewSummary {
    private final String title; private final java.util.List<Integer> ratings = new java.util.ArrayList<>();

    // Initialize this object's validated fields.
    public MovieReviewSummary(String title) { this.title = title; }

    // Add a rating after checking its allowed range.
    public void addRating(int rating) { if (rating < 1 || rating > 5) throw new IllegalArgumentException("Rating must be 1 through 5"); ratings.add(rating); }
    // Calculate the mean of the movie ratings.
    public double averageRating() { return ratings.stream().mapToInt(Integer::intValue).average().orElse(0); }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { MovieReviewSummary movie = new MovieReviewSummary("Arrival"); movie.addRating(5); movie.addRating(4); System.out.println(movie.averageRating()); }
}
