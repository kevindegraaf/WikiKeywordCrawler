package wikiKeywordCrawler.crawl;

import org.jsoup.nodes.Document;

public interface PageHandler {
    void handle(String url, Document page);
}
