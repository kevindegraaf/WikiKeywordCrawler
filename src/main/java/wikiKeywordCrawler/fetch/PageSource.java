package wikiKeywordCrawler.fetch;

import org.jsoup.nodes.Document;

import java.util.Optional;

public interface PageSource {
    Optional<Document> fetch(String url);
}
