package com.sherif.analyzer.service;

import com.sherif.analyzer.dto.AnalyzedStringResponse;
import com.sherif.analyzer.dto.FilterStringResponse;
import com.sherif.analyzer.dto.FiltersApplied;
import com.sherif.analyzer.dto.InterpretedQuery;
import com.sherif.analyzer.dto.ParsedFilters;
import com.sherif.analyzer.dto.StringRequestDTO;
import com.sherif.analyzer.utils.AnalyzerUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class AnalyzerService {
    // hashMap to store analyzed strings in memory
    final Map<String, AnalyzedStringResponse> analyzedStringResponseMap = new HashMap<>();

    // create a string and storing it
    public AnalyzedStringResponse create(StringRequestDTO requestDTO) {
        if (requestDTO.getValue() == null) {
            return null;
        }
        String value = requestDTO.getValue();
        int length = value.length();
        boolean isPalindrome = AnalyzerUtil.checkPalindrome(value);
        int uniqueCharacters = AnalyzerUtil.countUniqueCharacters(value);
        int wordCount = AnalyzerUtil.countWords(value);
        String sha256Hash = AnalyzerUtil.getSHA256Hash(value);
        Map<Character, Integer> characterFrequency = AnalyzerUtil.getCharacterFrequency(value);

        AnalyzedStringResponse response = new AnalyzedStringResponse();
        response.setId(sha256Hash);
        response.setCharacterFrequency(characterFrequency);
        response.setLength(length);
        response.setPalindrome(isPalindrome);
        response.setUniqueCharacters(uniqueCharacters);
        response.setWordCount(wordCount);
        response.setCreatedAt(LocalDateTime.now());
        analyzedStringResponseMap.put(value, response);
        return response;
    }

    // get a string
    public AnalyzedStringResponse get(String value) {
        return analyzedStringResponseMap.get(value);
    }

    public FilterStringResponse getWithFilters(Boolean isPalindrome, Integer minLength, Integer maxLength,
            Integer wordCount, String containsCharacter) {
        var filteredList = analyzedStringResponseMap.entrySet().stream().filter(entry -> {
            AnalyzedStringResponse response = entry.getValue();
            if (isPalindrome != null && response.isPalindrome() != isPalindrome) {
                return false;
            }
            if (minLength != null && response.getLength() < minLength) {
                return false;
            }
            if (maxLength != null && response.getLength() > maxLength) {
                return false;
            }
            if (wordCount != null && response.getWordCount() != wordCount) {
                return false;
            }
            if (containsCharacter != null && !entry.getKey().contains(containsCharacter)) {
                return false;
            }
            return true;
        }).map(Map.Entry::getValue).toList();

        FiltersApplied filtersApplied = new FiltersApplied(
                isPalindrome != null ? isPalindrome : false,
                minLength,
                maxLength,
                wordCount,
                containsCharacter);

        return new FilterStringResponse(filteredList, filteredList.size(), filtersApplied);
    }

    public FilterStringResponse getWithFilters(ParsedFilters parsedFilters) {
        Boolean isPalindrome = parsedFilters.isPalindrome();
        Integer minLength = parsedFilters.getMinLength();
        Integer maxLength = parsedFilters.getMaxLength();
        Integer wordCount = parsedFilters.getWordCount();
        String containsCharacter = parsedFilters.getContainsCharacter();
        return getWithFilters(isPalindrome, minLength, maxLength, wordCount, containsCharacter);
    }

    // delete a string, return true if deleted, false if not found
    public boolean delete(String value) {
        if (analyzedStringResponseMap.containsKey(value)) {
            analyzedStringResponseMap.remove(value);
            return true;
        }
        return false;
    }

    // check if string is already analyzed
    public boolean isStringAnalyzed(StringRequestDTO requestDTO) {
        return analyzedStringResponseMap.containsKey(requestDTO.getValue());
    }

}
