package wikiKeywordCrawler.crawl;

import org.jsoup.nodes.Document;
import wikiKeywordCrawler.config.CrawlSettings;
import wikiKeywordCrawler.fetch.PageSource;
import wikiKeywordCrawler.parse.LinkExtractor;

import java.time.Duration;
import java.time.Instant;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Crawler {
    private final PageSource source;
    private final LinkExtractor links;
    private final PageHandler handler;
    private static final Logger LOG = Logger.getLogger(Crawler.class.getName());

    private record QueueEntry(String url, int depth) {}

    public Crawler(PageSource source, LinkExtractor links, PageHandler handler) {
        this.source = source;
        this.links = links;
        this.handler = handler;
    }

    //TODO: shorten this function
    public CrawlResult crawl(CrawlSettings settings) {
        Instant startedAt = Instant.now();

        Set<String> visited = new HashSet<>();
        Queue<QueueEntry> queue = new ArrayDeque<>();

        int pagesHandled = 0;
        int depthReached = 0;
        boolean depthLimitHit = false;

        visited.add(settings.startUrl());
        queue.offer(new QueueEntry(settings.startUrl(), 0));

        while (!queue.isEmpty()) {
            if (pagesHandled >= settings.maxPages()) {
                return new CrawlResult(pagesHandled, depthReached, StopReason.MAX_PAGES,
                        Duration.between(startedAt, Instant.now()));
            }

            if(Duration.between(startedAt, Instant.now()).compareTo(settings.timeLimit()) > 0) {
                return new CrawlResult(pagesHandled, depthReached, StopReason.TIME_LIMIT,
                        Duration.between(startedAt, Instant.now()));
            }

            QueueEntry entry = queue.poll();

            LOG.log(Level.INFO, "Visiting {0} (depth {1})", new Object[]{entry.url(), entry.depth()});

            Optional<Document> fetched = source.fetch(entry.url());
            if (fetched.isEmpty()) {
                continue;
            }
            Document page = fetched.get();

            List<String> found = List.of();
            if (entry.depth() < settings.maxDepth()) {
                found = links.extract(page, settings.maxLinksPerPage());
            } else {
                depthLimitHit = true;
            }

            handler.handle(entry.url(), page);
            pagesHandled++;
            depthReached = Math.max(depthReached, entry.depth());

            for (String link : found) {
                if (visited.add(link)) {
                    queue.offer(new QueueEntry(link, entry.depth() + 1));
                }
            }
        }

        StopReason reason = depthLimitHit ? StopReason.MAX_DEPTH : StopReason.QUEUE_EMPTY;
        return new CrawlResult(pagesHandled, depthReached, reason, Duration.between(startedAt, Instant.now()));
    }
}
