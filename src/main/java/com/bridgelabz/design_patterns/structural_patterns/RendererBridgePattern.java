package com.bridgelabz.design_patterns.structural_patterns;

/**
 * Render a label through a renderer supplied independently of the caller.
 * Change the renderer without changing how the label is prepared.
 */
public class RendererBridgePattern {
    // Render a label through a renderer supplied independently of the caller.
    public static String render(String shape, java.util.function.Function<String, String> renderer) {
        if (shape == null || shape.isBlank()) throw new IllegalArgumentException("Shape is required"); return renderer.apply("Shape: " + shape);
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(render("circle", String::toUpperCase));
    }
}
