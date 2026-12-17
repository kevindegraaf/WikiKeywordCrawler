package wikiKeywordCrawler.text;

import java.util.List;

public class Tokenizer {

    public String[] splitString(String s) {
        var ts = s.trim();
        return ts.split(" ");
    }

    public List<String> normalizeWords(String[] words) {
        List<String> normalizedWords = new java.util.ArrayList<>(List.of());
        for (var word : words) {
            var lower = word.toLowerCase();
            var trimmed = lower.trim();
            var cleaned = trimmed.replaceAll("^[^\\p{L}\\p{N}]+|[^\\p{L}\\p{N}]+$", "");
            normalizedWords.add(cleaned);
        }

        return normalizedWords;
    }
}
