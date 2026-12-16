package wikiKeywordCrawler.crawl;

import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import wikiKeywordCrawler.keyword.KeywordCounter;
import wikiKeywordCrawler.parse.Parser;
import wikiKeywordCrawler.text.StopwordFilter;
import wikiKeywordCrawler.text.Tokenizer;

import java.util.List;
import java.util.Map;

public class PageAnalyzer implements PageHandler {

    private final Parser parser;
    private final Tokenizer tokenizer;
    private final StopwordFilter stopwords;
    private final KeywordCounter counter;

    public PageAnalyzer(Parser parser, Tokenizer tokenizer,
                        StopwordFilter stopwords, KeywordCounter counter) {
        this.parser = parser;
        this.tokenizer = tokenizer;
        this.stopwords = stopwords;
        this.counter = counter;
    }

    @Override
    public void handle(String url, Document page) {
        Element article = parser.selectArticle(page);
        parser.removeNoise(article);

        String articleString = parser.getArticleAsString(article);
        String[] split = tokenizer.splitString(articleString);
        List<String> normalized = tokenizer.normalizeWords(split);
        List<String> filtered = stopwords.filter(normalized);

        counter.add(filtered);
    }
}
