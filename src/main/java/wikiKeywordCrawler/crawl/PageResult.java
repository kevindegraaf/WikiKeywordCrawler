package wikiKeywordCrawler.crawl;

import java.util.List;
import java.util.Map;

public record PageResult(String url, List<Map.Entry<String, Integer>> topKeywords) {}

