package wikiKeywordCrawler.parse;

import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import wikiKeywordCrawler.crawl.UrlRules;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class LinkExtractor {
    private final UrlRules rules;
    private final Parser parser;

    public LinkExtractor(UrlRules rules, Parser parser) {
        this.rules = rules;
        this.parser = parser;
    }

    public List<String> extract(Document page, int maxLinks) {
        Element article = parser.selectArticle(page);
        if (article == null) {
            return List.of();
        }

        Set<String> urls = new LinkedHashSet<>();
        for (Element link : article.select("p a[href]")) {
            if (urls.size() >= maxLinks) {
                break;
            }
            String url = rules.normalize(link.attr("abs:href"));
            if (rules.isCrawlable(url)) {
                urls.add(url);
            }
        }
        return new ArrayList<>(urls);
    }
}
