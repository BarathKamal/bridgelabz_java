package com.bridgelabz.json_problems;

/**
 * Add indentation and line breaks around JSON containers and separators.
 * Assume the input is already valid JSON text.
 */
public class JsonPrettyPrinter {
    // Format JSON punctuation while leaving quoted strings unchanged.
    public static String prettyPrint(String json) {
        StringBuilder output = new StringBuilder();
        boolean inString = false;
        boolean escaped = false;
        int indent = 0;
        for (int index = 0; index < json.length(); index++) {
            char character = json.charAt(index);
            if (inString) {
                output.append(character);
                if (escaped) escaped = false;
                else if (character == '\\') escaped = true;
                else if (character == '"') inString = false;
            } else if (character == '"') { inString = true; output.append(character); }
            else if (character == '{' || character == '[') {
                output.append(character);
                indent++;
                if (index + 1 < json.length() && json.charAt(index + 1) != (character == '{' ? '}' : ']')) appendNewLine(output, indent);
            } else if (character == '}' || character == ']') {
                indent--;
                if (index > 0 && json.charAt(index - 1) != (character == '}' ? '{' : '[')) appendNewLine(output, indent);
                output.append(character);
            } else if (character == ',') { output.append(character); appendNewLine(output, indent); }
            else if (character == ':') output.append(": ");
            else if (!Character.isWhitespace(character)) output.append(character);
        }
        return output.toString();
    }

    // Add a newline and the requested number of indentation spaces.
    private static void appendNewLine(StringBuilder output, int indent) {
        output.append(System.lineSeparator()).append("  ".repeat(Math.max(0, indent)));
    }

    // Demonstrate formatting a compact JSON object.
    public static void main(String[] args) {
        System.out.println(prettyPrint("{\"name\":\"Asha\",\"scores\":[8,9]}"));
    }
}
