package wikiKeywordCrawler.crawl;

import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import wikiKeywordCrawler.keyword.KeywordCounter;
import wikiKeywordCrawler.parse.Parser;
import wikiKeywordCrawler.text.StopwordFilter;
import wikiKeywordCrawler.text.Tokenizer;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PageAnalyzer implements PageHandler {

    private final Parser parser;
    private final Tokenizer tokenizer;
    private final StopwordFilter stopwords;
    private final KeywordCounter counter;

    private static final Logger LOG = Logger.getLogger(PageAnalyzer.class.getName());
    private static final int KEYWORD_PER_PAGE = 10;

    public PageAnalyzer(Parser parser, Tokenizer tokenizer,
                        StopwordFilter stopwords, KeywordCounter counter) {
        this.parser = parser;
        this.tokenizer = tokenizer;
        this.stopwords = stopwords;
        this.counter = counter;
    }

    @Override
    public Optional<PageResult> handle(String url, Document page) {
        Element article = parser.selectArticle(page);

        if (article == null) {
            LOG.log(Level.WARNING, "Failed to get article for {0}", url);
            return Optional.empty();
        }

        parser.removeNoise(article);

        String articleString = parser.getArticleAsString(article);
        String[] split = tokenizer.splitString(articleString);
        List<String> normalized = tokenizer.normalizeWords(split);
        List<String> filtered = stopwords.filter(normalized);
        Map<String, Integer> counted = counter.count(filtered);

        return Optional.of(new PageResult(url, counter.top(counted, KEYWORD_PER_PAGE)));
    }
}
