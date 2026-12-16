package wikiKeywordCrawler.config;

import java.time.Duration;

public record CrawlSettings(String startUrl, int maxDepth, int maxPages,
                            int maxLinksPerPage, Duration timeLimit) {}
