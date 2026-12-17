package wikiKeywordCrawler.crawl;

public class UrlRules {
    private static final String ARTICLE_PREFIX = "https://en.wikipedia.org/wiki/";

    public boolean isCrawlable(String url) {
        if (!url.startsWith(ARTICLE_PREFIX)) {
            return false;
        }
        String title = url.substring(ARTICLE_PREFIX.length());
        return !title.isEmpty() && !title.contains(":") && !title.contains("?");
    }

    //TODO: expand normalizing for query strings, redlinks, old versions and special pages
    public String normalize(String url)
    {
        String trimmed = url.trim();

        return trimmed.replaceAll("#.*$", "");
    }
}
