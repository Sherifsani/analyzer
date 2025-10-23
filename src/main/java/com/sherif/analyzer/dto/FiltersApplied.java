package com.sherif.analyzer.dto;

public class FiltersApplied {
    private boolean isPalindrome;
    private Integer minLength;
    private Integer maxLength;
    private Integer wordCount;
    private String containsCharacter;

    public FiltersApplied(boolean isPalindrome, Integer minLength, Integer maxLength, Integer wordCount, String containsCharacter) {
        this.isPalindrome = isPalindrome;
        this.minLength = minLength;
        this.maxLength = maxLength;
        this.wordCount = wordCount;
        this.containsCharacter = containsCharacter;
    }

    public boolean isPalindrome() {
        return isPalindrome;
    }

    public void setPalindrome(boolean palindrome) {
        isPalindrome = palindrome;
    }

    public Integer getMinLength() {
        return minLength;
    }

    public void setMinLength(Integer minLength) {
        this.minLength = minLength;
    }

    public Integer getMaxLength() {
        return maxLength;
    }

    public void setMaxLength(Integer maxLength) {
        this.maxLength = maxLength;
    }

    public Integer getWordCount() {
        return wordCount;
    }

    public void setWordCount(Integer wordCount) {
        this.wordCount = wordCount;
    }

    public String getContainsCharacter() {
        return containsCharacter;
    }

    public void setContainsCharacter(String containsCharacter) {
        this.containsCharacter = containsCharacter;
    }
}
