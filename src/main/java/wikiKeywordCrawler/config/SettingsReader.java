package wikiKeywordCrawler.config;

import java.time.Duration;
import java.util.Scanner;

public class SettingsReader {
    private final Scanner scanner;

    private static final int DEFAULT_MAX_DEPTH = 0;
    private static final int DEFAULT_MAX_PAGES = 1;
    private static final int DEFAULT_MAX_LINKS = 0;
    private static final Duration DEFAULT_MAX_DURATION = Duration.ofMinutes(1);


    public SettingsReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public CrawlSettings read() {
        System.out.println("Starting URL: ");

        String url = scanner.nextLine();
        CrawlSettings settings = new CrawlSettings(url, DEFAULT_MAX_DEPTH, DEFAULT_MAX_PAGES, DEFAULT_MAX_LINKS, DEFAULT_MAX_DURATION);
        validate(settings);

        return settings;
    }

    // TODO: implement validation
    private void validate(CrawlSettings settings) {

    }
}
