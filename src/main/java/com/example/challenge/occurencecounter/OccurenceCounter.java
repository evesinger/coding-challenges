package com.example.challenge.occurencecounter;

import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
Given a list of words, return the k most frequent words.
words = ["apple", "banana", "apple", "orange", "banana", "apple"]
k = 2
 */
public class OccurenceCounter {
    public static List<String> countOccurences(List<String> words, Integer amount) {
        var frequencyMap = new HashMap<String, Integer>();

        words.forEach(word -> {
            var wordLow = word.toLowerCase();
            if (frequencyMap.containsKey(wordLow)) {
                var currFreq = frequencyMap.get(wordLow);
                frequencyMap.replace(wordLow, currFreq + 1);
            } else {
                frequencyMap.put(wordLow, 1);
            }
        });

        var sortedList = frequencyMap.entrySet().stream()
                .sorted(
                        Map.Entry.<String, Integer>comparingByValue().reversed()
                                .thenComparing(Map.Entry.comparingByKey())
                )
                .map(Map.Entry::getKey)
                .toList();

        if (sortedList.size() >= amount) {
            return sortedList.subList(0, amount);
        } else return Collections.emptyList();
    }
}
