package com.sherif.analyzer.utils;

import com.sherif.analyzer.dto.ParsedFilters;

import java.util.Locale;

public class NaturalLanguageParser {

    public static ParsedFilters parse(String query) {
        if (query == null || query.trim().isEmpty())
            throw new IllegalArgumentException("Empty query");
        String q = query.toLowerCase(Locale.ROOT).trim();
        ParsedFilters filters = new ParsedFilters();

        // simple heuristics
        if (q.contains("palindrom")) {
            filters.setIsPalindrome(true);
        }

        // word count: "single word", "two word", "one word" etc.
        if (q.contains("single word") || q.matches(".*\\bone\\b.*word.*")) {
            filters.setWordCount(1);
        } else if (q.matches(".*\\btwo\\b.*word.*") || q.contains("two word")) {
            filters.setWordCount(2);
        } else {
            // look for explicit "strings with N words" pattern
            var wc = extractNumberForPattern(q, "word");
            if (wc != null)
                filters.setWordCount(wc);
        }

        // length: "longer than N characters" or "longer than N"
        if (q.contains("longer than")) {
            Integer n = extractNumberAfterPhrase(q, "longer than");
            if (n != null)
                filters.setMinLength(n + (n > 0 ? 1 : 0));
        } else if (q.contains("longer")) {
            Integer n = extractNumberForPattern(q, "characters");
            if (n != null)
                filters.setMinLength(n + 1);
        }

        // contains character: "containing the letter z" or "contain the first vowel"
        if (q.contains("containing the letter")) {
            int idx = q.indexOf("containing the letter");
            String after = q.substring(idx + "containing the letter".length()).trim();
            if (!after.isEmpty()) {
                filters.setContainsCharacter(after.split("\\s+")[0]);
            }
        } else if (q.contains("containing the letter")) {
            // fallthrough
        } else if (q.contains("containing the letter")) {
            // no-op
        }

        // heuristic: "contain the first vowel" → contains_character = a
        if (q.contains("first vowel")) {
            filters.setContainsCharacter("a");
        }

        // simple single-character contains: "containing the letter z" or "containing z"
        if (filters.getContainsCharacter() == null) {
            if (q.contains("containing")) {
                // e.g. "strings containing the letter z" or "strings containing z"
                String[] parts = q.split("containing");
                if (parts.length > 1) {
                    String after = parts[1].trim();
                    after = after.replaceAll("the letter", "").trim();
                    if (!after.isEmpty()) {
                        String token = after.split("\\s+")[0];
                        // keep single char tokens
                        if (token.length() == 1) {
                            filters.setContainsCharacter(token);
                        } else if (token.length() > 1 && token.matches("[a-z]")) {
                            filters.setContainsCharacter(token);
                        }
                    }
                }
            }
        }

        return filters;
    }

    public static boolean hasConflictingFilters(ParsedFilters p) {
        // basic conflict detection: minLength > maxLength
        if (p.getMinLength() != null && p.getMaxLength() != null) {
            return p.getMinLength() > p.getMaxLength();
        }
        return false;
    }

    private static Integer extractNumberAfterPhrase(String q, String phrase) {
        int idx = q.indexOf(phrase);
        if (idx < 0)
            return null;
        String after = q.substring(idx + phrase.length()).trim();
        String[] tokens = after.split("\\s+");
        if (tokens.length == 0)
            return null;
        try {
            return Integer.parseInt(tokens[0].replaceAll("[^0-9]", ""));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static Integer extractNumberForPattern(String q, String pattern) {
        // find a number immediately preceding pattern, e.g. "10 characters"
        String[] tokens = q.split("\\s+");
        for (int i = 0; i < tokens.length; i++) {
            if (tokens[i].contains(pattern)) {
                if (i > 0) {
                    String prev = tokens[i - 1].replaceAll("[^0-9]", "");
                    if (!prev.isEmpty()) {
                        try {
                            return Integer.parseInt(prev);
                        } catch (NumberFormatException ex) {
                        }
                    }
                }
            }
        }
        return null;
    }
}
