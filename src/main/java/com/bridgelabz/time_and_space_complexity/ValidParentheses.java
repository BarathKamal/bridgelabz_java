package com.bridgelabz.time_and_space_complexity;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

/**
 * Check whether every opening bracket has a correctly ordered closing bracket.
 * Support parentheses, square brackets, and curly braces.
 */
// Time Complexity: O(n), where n is the number of characters.
// Space Complexity: O(n) in the worst case for the bracket stack.
public class ValidParentheses {
    // Use a stack to verify that each closing bracket matches the latest opener.
    public static boolean isValid(String text) {
        Map<Character, Character> closingToOpening = Map.of(')', '(', ']', '[', '}', '{');
        Deque<Character> openBrackets = new ArrayDeque<>();
        for (char character : text.toCharArray()) {
            if (character == '(' || character == '[' || character == '{') {
                openBrackets.push(character);
            } else if (closingToOpening.containsKey(character)) {
                if (openBrackets.isEmpty() || openBrackets.pop() != closingToOpening.get(character)) return false;
            }
        }
        return openBrackets.isEmpty();
    }

    // Demonstrate validating a bracket expression.
    public static void main(String[] args) {
        System.out.println(isValid("{[()]()}"));
    }
}
