package com.bridgelabz.design_patterns.structural_patterns;

/**
 * Route a request path to its registered controller name.
 * Return a not-found response when a path has no controller.
 */
public class FrontControllerRouter {
    // Route a request path to its registered controller name.
    public static String route(String path, java.util.Map<String, String> controllers) {
        return controllers.getOrDefault(path, "NOT_FOUND");
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(route("/orders", java.util.Map.of("/orders", "OrderController", "/users", "UserController")));
    }
}
