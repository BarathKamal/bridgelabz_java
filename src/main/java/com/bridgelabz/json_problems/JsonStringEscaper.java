package com.bridgelabz.json_problems;

/**
 * Escape a plain Java string as a JSON string literal.
 * Include surrounding quotes and escape control characters.
 */
public class JsonStringEscaper {
    // Return a quoted JSON string with special characters escaped.
    public static String escape(String value) {
        StringBuilder result = new StringBuilder("\"");
        for (char character : value.toCharArray()) {
            switch (character) {
                case '"' -> result.append("\\\"");
                case '\\' -> result.append("\\\\");
                case '\b' -> result.append("\\b");
                case '\f' -> result.append("\\f");
                case '\n' -> result.append("\\n");
                case '\r' -> result.append("\\r");
                case '\t' -> result.append("\\t");
                default -> {
                    if (character < 0x20) result.append(String.format("\\u%04x", (int) character));
                    else result.append(character);
                }
            }
        }
        return result.append('"').toString();
    }

    // Demonstrate escaping quotes and a line break in JSON text.
    public static void main(String[] args) {
        System.out.println(escape("Hello, \"Java\"\n"));
    }
}
