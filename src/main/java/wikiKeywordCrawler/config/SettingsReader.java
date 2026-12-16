package wikiKeywordCrawler.config;

import java.time.Duration;
import java.util.Scanner;

public class SettingsReader {
    private final Scanner scanner;

    private static final int DEFAULT_MAX_DEPTH = 1;
    private static final int DEFAULT_MAX_PAGES = 1;
    private static final int DEFAULT_MAX_LINKS = 10;
    private static final int DEFAULT_MAX_DURATION = 60;


    public SettingsReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public CrawlSettings read() {
        String url = ask("Starting URL");
        int depth = askInt("Max depth", DEFAULT_MAX_DEPTH);
        int pages = askInt("Max pages", DEFAULT_MAX_PAGES);
        int links = askInt("Max links per page", DEFAULT_MAX_LINKS);
        int seconds = askInt("Time limit (seconds)", DEFAULT_MAX_DURATION);

        CrawlSettings settings = new CrawlSettings(url, depth, pages, links, Duration.ofSeconds(seconds));
        validate(settings);

        return settings;
    }

    private String ask(String question) {
        System.out.print(question + ": ");
        return scanner.nextLine().trim();
    }

    private int askInt(String question, int defaultValue) {
        String answer = ask(question + " [" + defaultValue + "]");
        if (answer.isBlank()) {
            return defaultValue;
        }
        return Integer.parseInt(answer);
    }

    // TODO: implement validation
    private void validate(CrawlSettings settings) {

    }
}
