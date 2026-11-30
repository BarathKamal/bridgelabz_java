package com.bridgelabz.json_problems;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Check that JSON object and array brackets are properly nested.
 * Ignore bracket characters that appear inside JSON strings.
 */
public class JsonBracketValidator {
    // Validate matching braces and brackets while honoring string escapes.
    public static boolean hasBalancedContainers(String json) {
        Deque<Character> stack = new ArrayDeque<>();
        boolean inString = false;
        boolean escaped = false;
        for (char character : json.toCharArray()) {
            if (inString) {
                if (escaped) escaped = false;
                else if (character == '\\') escaped = true;
                else if (character == '"') inString = false;
            } else if (character == '"') inString = true;
            else if (character == '{' || character == '[') stack.push(character);
            else if (character == '}' || character == ']') {
                if (stack.isEmpty()) return false;
                char opening = stack.pop();
                if ((character == '}' && opening != '{') || (character == ']' && opening != '[')) return false;
            }
        }
        return !inString && stack.isEmpty();
    }

    // Demonstrate validating JSON container brackets.
    public static void main(String[] args) {
        System.out.println(hasBalancedContainers("{\"items\":[1,{\"text\":\"[ok]\"}]}"));
    }
}
