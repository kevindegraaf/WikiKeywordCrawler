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

    //TODO: extract logic to shorten this function
    public CrawlResult crawl(CrawlSettings settings) {
        Instant startedAt = Instant.now();

        Set<String> visited = new HashSet<>();
        Queue<QueueEntry> queue = new ArrayDeque<>();
        List<PageResult> results = new ArrayList<>();

        int pagesHandled = 0;
        int depthReached = 0;
        StopReason stopReason = null;
        boolean depthLimitHit = false;

        visited.add(settings.startUrl());
        queue.offer(new QueueEntry(settings.startUrl(), 0));

        while (!queue.isEmpty()) {
            QueueEntry entry = queue.poll();

            if (pagesHandled >= settings.maxPages()) { stopReason = StopReason.MAX_PAGES; break; }
            if (Duration.between(startedAt, Instant.now()).compareTo(settings.timeLimit()) > 0) {
                stopReason = StopReason.TIME_LIMIT;
                break;
            }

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

            handler.handle(entry.url(), page).ifPresent(results::add);
            pagesHandled++;
            depthReached = Math.max(depthReached, entry.depth());

            for (String link : found) {
                if (visited.add(link)) {
                    queue.offer(new QueueEntry(link, entry.depth() + 1));
                }
            }
        }

        if (stopReason == null) {
            stopReason = depthLimitHit ? StopReason.MAX_DEPTH : StopReason.QUEUE_EMPTY;
        }
        return new CrawlResult(pagesHandled, depthReached, stopReason, Duration.between(startedAt, Instant.now()), results);
    }
}
