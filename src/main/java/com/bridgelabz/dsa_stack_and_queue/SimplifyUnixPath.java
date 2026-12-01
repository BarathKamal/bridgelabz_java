package com.bridgelabz.dsa_stack_and_queue;

/**
 * Normalize an absolute Unix path by resolving dot segments.
 * Resolve .. by removing the previous directory when one exists.
 */
public class SimplifyUnixPath {
    // Normalize an absolute Unix path by resolving dot segments.
    public static String simplify(String path) {
        java.util.Deque<String> parts = new java.util.ArrayDeque<>();
                for (String part : path.split("/")) { if (part.isEmpty() || part.equals(".")) continue; if (part.equals("..")) { if (!parts.isEmpty()) parts.removeLast(); } else parts.addLast(part); }
                return "/" + String.join("/", parts);
    }

    // Run an example of this problem and display the result.
    public static void main(String[] args) {
        System.out.println(simplify("/home//user/../docs/./file"));
    }
}
