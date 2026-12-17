package wikiKeywordCrawler.app;

import wikiKeywordCrawler.config.CrawlSettings;
import wikiKeywordCrawler.config.SettingsReader;
import wikiKeywordCrawler.crawl.CrawlResult;
import wikiKeywordCrawler.crawl.Crawler;
import wikiKeywordCrawler.output.ResultFormatter;
import wikiKeywordCrawler.output.ResultWriter;

public class KeywordApp {
    private final SettingsReader settingsReader;
    private final Crawler crawler;
    private final ResultFormatter formatter;
    private final ResultWriter writer;

    public KeywordApp(SettingsReader settingsReader, Crawler crawler,
                      ResultFormatter printer, ResultWriter writer) {
        this.settingsReader = settingsReader;
        this.crawler = crawler;
        this.formatter = printer;
        this.writer = writer;
    }

    public void start() {
        CrawlSettings settings = settingsReader.read();
        CrawlResult result = crawler.crawl(settings);

        String formattedResult = formatter.format(result);
        System.out.print(formattedResult);
        writer.write(formattedResult).ifPresent(path -> System.out.println("Saved to " + path));
    }
}
