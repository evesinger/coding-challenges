package com.example.challenge.occurencecounter;

import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OccurenceCounterTest {

    @Test
    void countOccurences() {
        var words = List.of("apple", "banana", "apple", "orange", "banana", "apple");
        var frequency = 2;
        var result = OccurenceCounter.countOccurences(words, frequency);

        assertEquals(List.of("apple", "banana"), result);
    }

    @Test
    void countOccurencesReturnsEmptyForTooHighFrequency() {
        var words = List.of("apple", "banana", "apple", "orange", "banana", "apple");
        var frequency = 4;
        var result = OccurenceCounter.countOccurences(words, frequency);

        assertEquals(Collections.EMPTY_LIST, result);
    }

    @Test
    void countOccurencesReturnsEmptyForNoResults() {
        var words = Collections.EMPTY_LIST;
        var frequency = 2;
        var result = OccurenceCounter.countOccurences(words, frequency);

        assertEquals(Collections.EMPTY_LIST, result);
    }

    @Test
    void countOccurencesReturnsCorrectOrder() {
        var words = List.of("cat", "bird", "dog");
        var frequency = 3;
        var result = OccurenceCounter.countOccurences(words, frequency);

        assertEquals(List.of("bird", "cat", "dog"), result);
    }

    @Test
    void countOccurencesIgnoredCase() {
        var words = List.of("Apple", "banana", "apple", "orange", "Banana");
        var frequency = 2;
        var result = OccurenceCounter.countOccurences(words, frequency);

        assertEquals(List.of("apple", "banana"), result);
    }
}