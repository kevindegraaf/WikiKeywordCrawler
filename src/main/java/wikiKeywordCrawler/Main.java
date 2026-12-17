package wikiKeywordCrawler;

import wikiKeywordCrawler.app.KeywordApp;
import wikiKeywordCrawler.config.SettingsReader;
import wikiKeywordCrawler.crawl.Crawler;
import wikiKeywordCrawler.crawl.PageAnalyzer;
import wikiKeywordCrawler.crawl.UrlRules;
import wikiKeywordCrawler.fetch.PageFetcher;
import wikiKeywordCrawler.keyword.KeywordCounter;
import wikiKeywordCrawler.output.ResultFormatter;
import wikiKeywordCrawler.output.ResultWriter;
import wikiKeywordCrawler.parse.LinkExtractor;
import wikiKeywordCrawler.parse.Parser;
import wikiKeywordCrawler.text.StopwordFilter;
import wikiKeywordCrawler.text.StopwordLoader;
import wikiKeywordCrawler.text.Tokenizer;

import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var counter  = new KeywordCounter();
        var parser = new Parser();
        var stopwords = new StopwordFilter(new StopwordLoader().load("/Stopwords.txt"));
        var analyzer = new PageAnalyzer(parser, new Tokenizer(), stopwords, counter);
        var crawler  = new Crawler(new PageFetcher(), new LinkExtractor(new UrlRules(), parser), analyzer);

        new KeywordApp(new SettingsReader(new Scanner(System.in)),
                crawler, new ResultFormatter(), new ResultWriter(Path.of("crawlResults"))).start();
    }
}