package wikiKeywordCrawler.app;

import wikiKeywordCrawler.config.CrawlSettings;
import wikiKeywordCrawler.config.SettingsReader;
import wikiKeywordCrawler.crawl.CrawlResult;
import wikiKeywordCrawler.crawl.Crawler;
import wikiKeywordCrawler.keyword.KeywordCounter;
import wikiKeywordCrawler.output.ResultPrinter;

public class KeywordApp {
    private final SettingsReader settingsReader;
    private final Crawler crawler;
    private final ResultPrinter printer;

    public KeywordApp(SettingsReader settingsReader, Crawler crawler,
                      ResultPrinter printer) {
        this.settingsReader = settingsReader;
        this.crawler = crawler;
        this.printer = printer;
    }

    public void start() {
        CrawlSettings settings = settingsReader.read();
        CrawlResult result = crawler.crawl(settings);

        printer.print(result);
    }
}
