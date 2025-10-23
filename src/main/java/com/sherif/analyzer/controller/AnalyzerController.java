package com.sherif.analyzer.controller;

import com.sherif.analyzer.dto.AnalyzedStringResponse;
import com.sherif.analyzer.dto.FilterStringResponse;
import com.sherif.analyzer.dto.InterpretedQuery;
import com.sherif.analyzer.dto.StringRequestDTO;
import com.sherif.analyzer.utils.NaturalLanguageParser;
import com.sherif.analyzer.service.AnalyzerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AnalyzerController {

    private final AnalyzerService analyzerService;

    public AnalyzerController(AnalyzerService analyzerService) {
        this.analyzerService = analyzerService;
    }

    @PostMapping("/strings")
    public ResponseEntity<AnalyzedStringResponse> create(@RequestBody StringRequestDTO requestDTO) {
        if (requestDTO == null) {
            return ResponseEntity.badRequest().build();
        }
        if (analyzerService.isStringAnalyzed(requestDTO)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        AnalyzedStringResponse response = analyzerService.create(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/strings/{input}")
    public ResponseEntity<AnalyzedStringResponse> get(@PathVariable String input) {
        return ResponseEntity.ok(analyzerService.get(input));
    }

    @GetMapping("")
    public ResponseEntity<FilterStringResponse> getWithFilters(
            // accept both snake_case and camelCase query params and coalesce
            @RequestParam(value = "is_palindrome", required = false) Boolean is_palindrome,
            @RequestParam(value = "isPalindrome", required = false) Boolean isPalindromeCamel,

            @RequestParam(value = "min_length", required = false) Integer min_length,
            @RequestParam(value = "minLength", required = false) Integer minLengthCamel,

            @RequestParam(value = "max_length", required = false) Integer max_length,
            @RequestParam(value = "maxLength", required = false) Integer maxLengthCamel,

            @RequestParam(value = "word_count", required = false) Integer word_count,
            @RequestParam(value = "wordCount", required = false) Integer wordCountCamel,

            @RequestParam(value = "contains_character", required = false) String contains_character,
            @RequestParam(value = "containsCharacter", required = false) String containsCharacterCamel) {
        Boolean effectiveIsPalindrome = is_palindrome != null ? is_palindrome : isPalindromeCamel;
        Integer effectiveMinLength = min_length != null ? min_length : minLengthCamel;
        Integer effectiveMaxLength = max_length != null ? max_length : maxLengthCamel;
        Integer effectiveWordCount = word_count != null ? word_count : wordCountCamel;
        String effectiveContainsCharacter = contains_character != null ? contains_character : containsCharacterCamel;

        FilterStringResponse filteredResponse = analyzerService.getWithFilters(
                effectiveIsPalindrome, effectiveMinLength, effectiveMaxLength, effectiveWordCount,
                effectiveContainsCharacter);
        return ResponseEntity.ok(filteredResponse);
    }

    @GetMapping("/strings/filter-by-natural-language")
    public ResponseEntity<?> filterByNaturalLanguage(@RequestParam String query) {
        try {
            var parsedFilters = NaturalLanguageParser.parse(query);
            if (NaturalLanguageParser.hasConflictingFilters(parsedFilters)) {
                return ResponseEntity.unprocessableEntity().body("Query parsed but resulted in conflicting filters");
            }
            FilterStringResponse filteredResponse = analyzerService.getWithFilters(
                    parsedFilters.isPalindrome(),
                    parsedFilters.getMinLength(),
                    parsedFilters.getMaxLength(),
                    parsedFilters.getWordCount(),
                    parsedFilters.getContainsCharacter());
            InterpretedQuery interpretedQuery = new InterpretedQuery(query, parsedFilters);
            // attach interpretation to response
            filteredResponse.setInterpretedQuery(interpretedQuery);
            return ResponseEntity.ok(filteredResponse);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Unable to parse natural language query");
        }
    }

    @DeleteMapping("/strings/{string_value}")
    public ResponseEntity<Void> deleteString(@PathVariable("string_value") String stringValue) {
        boolean deleted = analyzerService.delete(stringValue);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.noContent().build();
    }
}
