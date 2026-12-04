package com.bridgelabz.json_problems;

/**
 * Count fields in a JSON object without counting nested object fields.
 * Assume the input is syntactically valid JSON text.
 */
public class JsonTopLevelFieldCounter {
    // Count commas at object depth one while ignoring quoted text.
    public static int count(String json) {
        boolean inString = false;
        boolean escaped = false;
        int depth = 0;
        int commas = 0;
        boolean hasField = false;
        for (int index = 0; index < json.length(); index++) {
            char character = json.charAt(index);
            if (inString) {
                if (escaped) escaped = false;
                else if (character == '\\') escaped = true;
                else if (character == '"') inString = false;
            } else if (character == '"') inString = true;
            else if (character == '{') { if (depth == 0) hasField = false; depth++; }
            else if (character == '}') depth--;
            else if (depth == 1 && character == ':') hasField = true;
            else if (depth == 1 && character == ',') commas++;
        }
        return hasField ? commas + 1 : 0;
    }

    // Demonstrate counting only the fields on the outer object.
    public static void main(String[] args) {
        System.out.println(count("{\"name\":\"Asha\",\"address\":{\"city\":\"Pune\"}}"));
    }
}
