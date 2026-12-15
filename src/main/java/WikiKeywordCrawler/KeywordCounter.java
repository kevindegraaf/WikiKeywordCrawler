package WikiKeywordCrawler;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class KeywordCounter {

    public String[] splitString(String s) {
        var ts = s.trim();
        return ts.split(" ");
    }

    public List<String> normalizeWords(String[] words) {
        List<String> normalizedWords = new java.util.ArrayList<>(List.of());
        for (var word : words) {
            var lower = word.toLowerCase();
            var cleaned = lower.replaceAll("^[^\\p{L}\\p{N}]+|[^\\p{L}\\p{N}]+$", "");
            normalizedWords.add(cleaned);
        }

        return normalizedWords;
    }

    public Map<String, Integer> countWords(List<String> words) {
        Map<String, Integer> wordCounts = new java.util.HashMap<>(Map.of());

        for (var word : words) {
            if (wordCounts.containsKey(word)) {
                wordCounts.compute(word, (k, current) -> current + 1);
            } else {
                wordCounts.put(word, 1);
            }
        }

        return wordCounts;
    }

    public List<Map.Entry<String, Integer>> getTopKeywords(Map<String, Integer> wordCounts) {
        var entries = wordCounts.entrySet();
        var listEntries = new ArrayList<>(entries);
        listEntries.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        return listEntries.stream().limit(10).collect(Collectors.toList());
    }

    public void outputTopKeywords(List<Map.Entry<String, Integer>> topKeywords) {
        System.out.printf("Top %d keywords for the given URL: %n", topKeywords.size());

        for(int i = 1; i < topKeywords.size() - 1; i++) {
            Map.Entry<String, Integer> entry = topKeywords.get(i);
            System.out.printf("%d. keyword: %s, frequency: %d %n",i, entry.getKey(), entry.getValue());
        }
    }
}
