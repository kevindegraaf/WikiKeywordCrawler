package wikiKeywordCrawler.crawl;

import org.jsoup.nodes.Document;
import wikiKeywordCrawler.config.CrawlSettings;
import wikiKeywordCrawler.fetch.PageSource;
import wikiKeywordCrawler.parse.LinkExtractor;

import java.time.Duration;

public class Crawler {
    private final PageSource source;
    private final LinkExtractor links;
    private final PageHandler handler;

    public Crawler(PageSource source, LinkExtractor links, PageHandler handler) {
        this.source = source;
        this.links = links;
        this.handler = handler;
    }

    public CrawlResult crawl(CrawlSettings settings) {
        var doc = source.fetch(settings.startUrl());

        doc.ifPresent(elements -> handler.handle(settings.startUrl(), elements));
        return new CrawlResult(1, 1, StopReason.MAX_DEPTH, Duration.ZERO);
    }
}
