package wikiKeywordCrawler.keyword;

import java.util.*;
import java.util.stream.Collectors;

public class KeywordCounter {
    private final Map<String, Integer> totals = new HashMap<>();

    public void add(List<String> words) {
        for (var word : words) {
            if (totals.containsKey(word)) {
                totals.compute(word, (k, current) -> current + 1);
            } else {
                totals.put(word, 1);
            }
        }
    }

    public List<Map.Entry<String, Integer>> top(int n) {
        var entries = totals.entrySet();
        var listEntries = new ArrayList<>(entries);
        listEntries.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        return listEntries.stream().limit(n).collect(Collectors.toList());
    }
}
