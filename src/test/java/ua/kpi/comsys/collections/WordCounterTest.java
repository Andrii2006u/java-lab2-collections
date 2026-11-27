package ua.kpi.comsys.collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class WordCounterTest {

    private final WordCounter counter = new WordCounter();

    @Test
    void countWordsHandlesCaseAndRepeats() {
        Map<String, Integer> result = counter.countWords(List.of("Java is fun, JAVA!"));

        assertEquals(Map.of("java", 2, "is", 1, "fun", 1), result);
    }

    @Test
    void countWordsAcrossMultipleLines() {
        List<String> lines = List.of("one two", "two three", "THREE three");

        Map<String, Integer> result = counter.countWords(lines);

        assertEquals(Map.of("one", 1, "two", 2, "three", 3), result);
    }

    @Test
    void doesNotMergeWordsBetweenLines() {
        Set<String> unique = counter.getUniqueWords(List.of("hello", "world"));

        assertEquals(Set.of("hello", "world"), unique);
    }

    @Test
    void splitsWordsByPunctuationAndNonLatinChars() {
        List<String> lines = List.of("don't e-mail user_1 2026 Привіт café!");

        Map<String, Integer> result = counter.countWords(lines);

        assertEquals(
                Map.of("don", 1, "t", 1, "e", 1, "mail", 1, "user", 1, "1", 1, "2026", 1, "caf", 1),
                result);
    }

    @Test
    void getUniqueWordsReturnsUniqueLowercaseWords() {
        List<String> lines = List.of("Alpha beta ALPHA", "gamma Beta 42");

        Set<String> unique = counter.getUniqueWords(lines);

        assertEquals(Set.of("alpha", "beta", "gamma", "42"), unique);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t\n", "--- !!! ???", "Тільки кирилиця"})
    void returnsEmptyWhenLinesContainNoLatinWords(String line) {
        List<String> lines = Arrays.asList(line);

        assertTrue(counter.countWords(lines).isEmpty());
        assertTrue(counter.getUniqueWords(lines).isEmpty());
    }

    @Test
    void returnsEmptyForEmptyList() {
        assertTrue(counter.countWords(List.of()).isEmpty());
        assertTrue(counter.getUniqueWords(List.of()).isEmpty());
    }

    @Test
    void skipsNullElementsInsideList() {
        List<String> lines = Arrays.asList("java", null, "gradle java");

        assertEquals(Map.of("java", 2, "gradle", 1), counter.countWords(lines));
        assertEquals(Set.of("java", "gradle"), counter.getUniqueWords(lines));
    }

    @Test
    void returnedCollectionsCanBeModifiedSafely() {
        List<String> lines = List.of("first second");

        Map<String, Integer> counts = counter.countWords(lines);
        counts.clear();

        Set<String> unique = counter.getUniqueWords(lines);
        unique.add("third");

        assertEquals(Map.of("first", 1, "second", 1), counter.countWords(lines));
    }

    @Test
    void throwsExceptionWhenInputListIsNull() {
        assertThrows(IllegalArgumentException.class, () -> counter.countWords(null));
        assertThrows(IllegalArgumentException.class, () -> counter.getUniqueWords(null));
    }
}
