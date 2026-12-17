package wikiKeywordCrawler.fetch;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.io.IOException;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PageFetcher implements PageSource {

    private static final Logger LOG = Logger.getLogger(PageFetcher.class.getName());
    private static final long REQUEST_DELAY_MS = 300;

    @Override
    public Optional<Document> fetch(String url) {
        pause();

        try {
            return Optional.of(Jsoup.connect(url)
                    .userAgent("DikkeWikiScraper/1.0 (testemail@test.nl)")
                    .timeout(10_000)
                    .get());

        } catch (IOException e) {
            LOG.log(Level.WARNING, "Could not fetch {0}: {1}", new Object[]{url, e.getMessage()});
            return Optional.empty();
        }
    }

    private void pause() {
        try {
            Thread.sleep(REQUEST_DELAY_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}