package com.sherif.analyzer.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class AnalyzedStringResponse {
    private int length;
    private boolean isPalindrome;
    private int uniqueCharacters;
    private int wordCount;
    private String id;
    private Map<Character, Integer> characterFrequency;
    private LocalDateTime createdAt;

    public AnalyzedStringResponse() {

    }

    public AnalyzedStringResponse(int length, boolean isPalindrome, int uniqueCharacters, int wordCount, String sha256Hash, Map<Character, Integer> characterFrequency) {
        this.length = length;
        this.isPalindrome = isPalindrome;
        this.uniqueCharacters = uniqueCharacters;
        this.wordCount = wordCount;
        this.id = sha256Hash;
        this.characterFrequency = characterFrequency;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public boolean isPalindrome() {
        return isPalindrome;
    }

    public void setPalindrome(boolean palindrome) {
        isPalindrome = palindrome;
    }

    public int getUniqueCharacters() {
        return uniqueCharacters;
    }

    public void setUniqueCharacters(int uniqueCharacters) {
        this.uniqueCharacters = uniqueCharacters;
    }

    public int getWordCount() {
        return wordCount;
    }

    public void setWordCount(int wordCount) {
        this.wordCount = wordCount;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Map<Character, Integer> getCharacterFrequency() {
        return characterFrequency;
    }

    public void setCharacterFrequency(Map<Character, Integer> characterFrequency) {
        this.characterFrequency = characterFrequency;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
