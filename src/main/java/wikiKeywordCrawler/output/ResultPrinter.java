package wikiKeywordCrawler.output;

import java.util.List;
import java.util.Map;

public class ResultPrinter {

    public void outputTopKeywords(List<Map.Entry<String, Integer>> topKeywords) {
        System.out.printf("Top %d keywords for the given URL: %n", topKeywords.size());

        for(int i = 1; i < topKeywords.size() - 1; i++) {
            Map.Entry<String, Integer> entry = topKeywords.get(i);
            System.out.printf("%d. keyword: %s, frequency: %d %n",i, entry.getKey(), entry.getValue());
        }
    }

}
