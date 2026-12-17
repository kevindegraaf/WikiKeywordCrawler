package wikiKeywordCrawler.output;

import wikiKeywordCrawler.crawl.CrawlResult;
import wikiKeywordCrawler.crawl.PageResult;

import java.util.List;
import java.util.Map;

public class ResultPrinter {

    public void print(CrawlResult result) {
        System.out.printf("Crawl finished %n");
        System.out.printf("Pages crawled: %s %n", result.pagesVisited());
        System.out.printf("Stop reason: %s %n", result.stopReason());
        System.out.printf("Time elapsed: %s seconds %n", result.elapsed().getSeconds());
        System.out.printf("Depth reached: %s %n", result.depthReached());

        for (var pageResult : result.pages()) {
            List<Map.Entry<String, Integer>> topKeywords = pageResult.topKeywords();
            System.out.printf("Top %d keywords for, %s: %n", topKeywords.size() , pageResult.url());

            for (int i = 0; i < topKeywords.size(); i++) {
                Map.Entry<String, Integer> entry = topKeywords.get(i);
                System.out.printf("%d. keyword: %s, frequency: %d %n", i + 1, entry.getKey(), entry.getValue());
            }

            System.out.printf("%n");
        }
    }
}
