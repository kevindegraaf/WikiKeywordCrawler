package wikiKeywordCrawler.parse;

import org.jsoup.nodes.Document;
import wikiKeywordCrawler.crawl.UrlRules;

import java.util.List;

public class LinkExtractor {
    private final UrlRules rules;

    public LinkExtractor(UrlRules rules) {
        this.rules = rules;
    }

    public List<String> extract(Document page, int maxLinks) {
        throw new UnsupportedOperationException("TODO");
    }
}
