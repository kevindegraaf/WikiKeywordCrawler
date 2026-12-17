package wikiKeywordCrawler.output;

import wikiKeywordCrawler.crawl.CrawlResult;

public class ResultFormatter {

    public String format(CrawlResult result) {
        var sb = new StringBuilder();

        sb.append("Pages crawled: %d%n".formatted(result.pagesVisited()));
        sb.append("Stop reason: %s%n".formatted(result.stopReason()));
        sb.append("Time elapsed: %d seconds%n".formatted(result.elapsed().getSeconds()));
        sb.append("Depth reached: %d%n%n".formatted(result.depthReached()));

        for (var page : result.pages()) {
            var top = page.topKeywords();
            sb.append("Top %d keywords for %s:%n".formatted(top.size(), page.url()));
            for (int i = 0; i < top.size(); i++) {
                var e = top.get(i);
                sb.append("%d. keyword: %s, frequency: %d%n".formatted(i + 1, e.getKey(), e.getValue()));
            }
            sb.append("%n".formatted());
        }
        return sb.toString();
    }
}
