package com.bridgelabz.java_strings.level_3;

/**
 * Shift letters by a fixed amount while preserving letter case.
 * Leave digits, spaces, and punctuation unchanged.
 */
public class CaesarCipher {
    // Shift letters by a fixed amount while preserving letter case.
    public static String encode(String text, int shift) {
        int offset = Math.floorMod(shift, 26); StringBuilder result = new StringBuilder();
                for (char character : text.toCharArray()) { if (character >= 'a' && character <= 'z') result.append((char)('a' + (character - 'a' + offset) % 26)); else if (character >= 'A' && character <= 'Z') result.append((char)('A' + (character - 'A' + offset) % 26)); else result.append(character); }
                return result.toString();
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(encode("Meet at 5!", 3));
    }
}
