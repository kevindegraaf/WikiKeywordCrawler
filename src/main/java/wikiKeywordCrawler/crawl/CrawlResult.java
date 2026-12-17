package wikiKeywordCrawler.crawl;

import java.time.Duration;
import java.util.List;

public record CrawlResult(int pagesVisited, int depthReached, StopReason stopReason,
                          Duration elapsed, List<PageResult> pages) {}