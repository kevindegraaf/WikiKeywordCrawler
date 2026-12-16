package wikiKeywordCrawler.crawl;

import java.time.Duration;

public record CrawlResult(int pagesVisited, int depthReached,
                          StopReason stopReason, Duration elapsed) {}
