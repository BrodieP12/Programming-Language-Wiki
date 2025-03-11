package org.example.shared;

/**
 * Utility class for string operations, such as escaping HTML.
 */
public class StringUtils {

    /**
     * Escapes HTML special characters in a string to prevent XSS attacks.
     *
     * @param input The input string to escape.
     * @return The escaped string.
     */
    public static String escapeHtml(String input) {
        if (input == null) return "";
        return input.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#x27;");
    }
}
