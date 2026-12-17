package wikiKeywordCrawler.crawl;

import org.jsoup.nodes.Document;

import java.util.Optional;

public interface PageHandler {
    Optional<PageResult> handle(String url, Document page);
}
