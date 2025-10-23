package com.sherif.analyzer;

import com.sherif.analyzer.dto.AnalyzedStringResponse;
import com.sherif.analyzer.dto.FilterStringResponse;
import com.sherif.analyzer.dto.ParsedFilters;
import com.sherif.analyzer.dto.StringRequestDTO;
import com.sherif.analyzer.service.AnalyzerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AnalyzerServiceFilterTests {

    AnalyzerService service;

    @BeforeEach
    void setup() {
        service = new AnalyzerService();
        service.create(new StringRequestDTO("racecar")); // palindrome single word len 7
        service.create(new StringRequestDTO("hello world")); // two words len 11
        service.create(new StringRequestDTO("zzzzzzzzzzzz")); // single word len 12 contains z
        service.create(new StringRequestDTO("a man a plan a canal panama")); // palindrome phrase
    }

    @Test
    void testFilterPalindrome() {
        FilterStringResponse resp = service.getWithFilters(true, null, null, null, null);
        assertNotNull(resp);
        assertTrue(resp.getCount() >= 1);
        // ensure all returned are palindromes
        for (AnalyzedStringResponse r : resp.getData()) {
            assertTrue(r.isPalindrome());
        }
    }

    @Test
    void testFilterWordCount() {
        FilterStringResponse resp = service.getWithFilters(null, null, null, 1, null);
        assertNotNull(resp);
        assertTrue(resp.getCount() >= 2); // racecar and zzz...
        for (AnalyzedStringResponse r : resp.getData()) {
            assertEquals(1, r.getWordCount());
        }
    }

    @Test
    void testFilterMinLength() {
        FilterStringResponse resp = service.getWithFilters(null, 11, null, null, null);
        assertNotNull(resp);
        // hello world is 11, zzz... is 12
        assertTrue(resp.getCount() >= 2);
        for (AnalyzedStringResponse r : resp.getData()) {
            assertTrue(r.getLength() >= 11);
        }
    }

    @Test
    void testFilterContainsCharacter() {
        FilterStringResponse resp = service.getWithFilters(null, null, null, null, "z");
        assertNotNull(resp);
        assertEquals(1, resp.getCount());
        assertTrue(resp.getData().get(0).getLength() >= 1);
    }

    @Test
    void testCombinedFilters() {
        // palindrome and single word should match racecar
        FilterStringResponse resp = service.getWithFilters(true, null, null, 1, null);
        assertNotNull(resp);
        boolean foundRacecar = resp.getData().stream().anyMatch(d -> d.getLength() == 7);
        assertTrue(foundRacecar);
    }
}
