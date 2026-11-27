package ua.kpi.comsys.collections;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Частотний аналізатор тексту.
 */
public class WordCounter {

    private static final Pattern LATIN_WORD = Pattern.compile("[A-Za-z0-9]+");

    /**
     * Підраховує кількість входжень кожного латинського буквено-цифрового слова у списку рядків.
     */
    public Map<String, Integer> countWords(List<String> textLines) {
        if (textLines == null) {
            throw new IllegalArgumentException("textLines cannot be null");
        }

        Map<String, Integer> wordCounts = new HashMap<>();
        for (String line : textLines) {
            if (line == null || line.isEmpty()) {
                continue;
            }
            Matcher matcher = LATIN_WORD.matcher(line);
            while (matcher.find()) {
                String word = matcher.group().toLowerCase(Locale.ROOT);
                wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
            }
        }
        return wordCounts;
    }

    /**
     * Повертає множину унікальних слів із переданих рядків тексту.
     */
    public Set<String> getUniqueWords(List<String> textLines) {
        return new HashSet<>(countWords(textLines).keySet());
    }
}
