package com.bridgelabz.json_problems;

import java.util.ArrayList;
import java.util.List;

// Helpers for scanning quoted strings and simple JSON property names.
final class JsonStringScanner {
    // Return the closing quote index, or -1 when the quoted string is incomplete.
    static int stringEnd(String json, int quoteIndex) {
        boolean escaped = false;
        for (int index = quoteIndex + 1; index < json.length(); index++) {
            char character = json.charAt(index);
            if (escaped) escaped = false;
            else if (character == '\\') escaped = true;
            else if (character == '"') return index;
        }
        return -1;
    }

    // Decode the characters between a quoted JSON string's delimiters.
    static String decode(String json, int quoteIndex, int endIndex) {
        StringBuilder value = new StringBuilder();
        for (int index = quoteIndex + 1; index < endIndex; index++) {
            char character = json.charAt(index);
            if (character != '\\') value.append(character);
            else if (++index < endIndex) {
                char escaped = json.charAt(index);
                switch (escaped) {
                    case '"' -> value.append('"');
                    case '\\' -> value.append('\\');
                    case '/' -> value.append('/');
                    case 'b' -> value.append('\b');
                    case 'f' -> value.append('\f');
                    case 'n' -> value.append('\n');
                    case 'r' -> value.append('\r');
                    case 't' -> value.append('\t');
                    case 'u' -> {
                        if (index + 4 < endIndex) {
                            value.append((char) Integer.parseInt(json.substring(index + 1, index + 5), 16));
                            index += 4;
                        }
                    }
                    default -> value.append(escaped);
                }
            }
        }
        return value.toString();
    }

    // Find ranges of quoted string values belonging to the requested field name.
    static List<int[]> fieldValueRanges(String json, String fieldName) {
        List<int[]> ranges = new ArrayList<>();
        for (int index = 0; index < json.length(); index++) {
            if (json.charAt(index) != '"') continue;
            int end = stringEnd(json, index);
            if (end < 0) break;
            if (decode(json, index, end).equals(fieldName)) {
                int cursor = end + 1;
                while (cursor < json.length() && Character.isWhitespace(json.charAt(cursor))) cursor++;
                if (cursor < json.length() && json.charAt(cursor++) == ':') {
                    while (cursor < json.length() && Character.isWhitespace(json.charAt(cursor))) cursor++;
                    if (cursor < json.length() && json.charAt(cursor) == '"') {
                        int valueEnd = stringEnd(json, cursor);
                        if (valueEnd >= 0) ranges.add(new int[] {cursor, valueEnd});
                    }
                }
            }
            index = end;
        }
        return ranges;
    }

    // Extract property names by locating quoted strings followed by colons.
    static List<String> keys(String json) {
        List<String> keys = new ArrayList<>();
        for (int index = 0; index < json.length(); index++) {
            if (json.charAt(index) != '"') continue;
            int end = stringEnd(json, index);
            if (end < 0) break;
            int cursor = end + 1;
            while (cursor < json.length() && Character.isWhitespace(json.charAt(cursor))) cursor++;
            if (cursor < json.length() && json.charAt(cursor) == ':') keys.add(decode(json, index, end));
            index = end;
        }
        return keys;
    }
}
