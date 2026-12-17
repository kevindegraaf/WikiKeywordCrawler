package wikiKeywordCrawler.text;

import java.util.List;
import java.util.Locale;

public class Tokenizer {

    private static final int MIN_WORD_LENGTH = 3;

    public String[] splitString(String s) {
        var ts = s.trim();
        return ts.split(" ");
    }

    public List<String> normalizeWords(String[] words) {
        List<String> normalizedWords = new java.util.ArrayList<>(List.of());
        for (var word : words) {
            var lower = word.toLowerCase(Locale.ROOT);
            var cleaned = lower.replaceAll("^[^\\p{L}\\p{N}]+|[^\\p{L}\\p{N}]+$", "");

            if (cleaned.length() >= MIN_WORD_LENGTH) {
                normalizedWords.add(cleaned);
            }
        }

        return normalizedWords;
    }
}
