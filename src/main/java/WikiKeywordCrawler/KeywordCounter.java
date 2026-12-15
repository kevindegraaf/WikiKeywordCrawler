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
            var lcs = word.toLowerCase();
            var rps = lcs.replaceAll("^[^\\p{L}\\p{N}]+|[^\\p{L}\\p{N}]+$", "");
            normalizedWords.add(rps);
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

    public List<Map.Entry<String, Integer>> getTopTenKeywords(Map<String, Integer> wordCounts) {
        var dingen = wordCounts.entrySet();
        var arrayDingen = new ArrayList<>(dingen);
        arrayDingen.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        return arrayDingen.stream().limit(10).collect(Collectors.toList());
    }

    public void outputTopKeywords(List<Map.Entry<String, Integer>> topKeywords) {
        var i = 1;

        System.out.printf("Top %d keywords for the given URL: %n", topKeywords.size());
        for (var entry : topKeywords) {
            System.out.printf("%d. keyword: %s, frequency: %d %n",i, entry.getKey(), entry.getValue());
            i +=1;
        }
    }
}
