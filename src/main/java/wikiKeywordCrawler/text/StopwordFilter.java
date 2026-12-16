package wikiKeywordCrawler.text;

import java.util.List;
import java.util.Set;

public class StopwordFilter {

    private final Set<String> stopwords;

    public StopwordFilter(Set<String> stopwords) {
        this.stopwords = stopwords;
    }

    public List<String> filter(List<String> words) {
        return words.stream().filter(word -> !stopwords.contains(word)).toList();
    }
}
