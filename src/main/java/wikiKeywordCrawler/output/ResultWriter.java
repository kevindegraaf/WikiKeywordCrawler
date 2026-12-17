package wikiKeywordCrawler.output;

import wikiKeywordCrawler.crawl.CrawlResult;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ResultWriter {
    private static final Logger LOG = Logger.getLogger(ResultWriter.class.getName());
    private static final DateTimeFormatter STAMP = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    private final Path folder;

    public ResultWriter(Path folder) { this.folder = folder; }

    public Optional<Path> write(String text) {
        Path file = folder.resolve("crawlResult" + LocalDateTime.now().format(STAMP) + ".txt");
        try {
            Files.createDirectories(folder);
            return Optional.of(Files.writeString(file, text));
        } catch (IOException e) {
            LOG.log(Level.WARNING, "Could not write {0}: {1}", new Object[]{file, e.getMessage()});
            return Optional.empty();
        }
    }
}
