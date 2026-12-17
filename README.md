# Wikipedia Keyword Crawler

A terminal application that takes an English Wikipedia article URL, crawls that page and the articles it links to, and prints the top 10 keywords for every page it visits. Keywords are the most frequent words in an article after stopwords (such as "the" and "of") have been removed.

The results are printed to the terminal and also saved to a file.

## Requirements

- JDK 17
- No separate Maven installation is needed: the project includes the Maven Wrapper (`mvnw`). If you already have Maven, `mvn` works as well.

## Build and run

**Windows (PowerShell)**

```
.\mvnw.cmd package
java -Dfile.encoding=UTF-8 -jar target\WikiKeywordCrawler-1.0-SNAPSHOT.jar
```

**macOS / Linux**

```
./mvnw package
java -jar target/WikiKeywordCrawler-1.0-SNAPSHOT.jar
```

`package` builds a single jar that includes the jsoup dependency. Run the jar from the project folder, because the output folder is created relative to the folder you start it from. You can also run `Main` directly from an IDE.

## Usage

The application asks for the settings below. Press Enter to accept the default shown in brackets.

| Setting | Default | Meaning |
|---|---|---|
| Starting URL | (none) | An English Wikipedia article, e.g. `https://en.wikipedia.org/wiki/Hamster` |
| Max depth | 1 | How many link levels to follow from the start page (0 = only the start page) |
| Max pages | 1 | Stop after this many pages have been analysed |
| Max links per page | 10 | How many links to follow from each page |
| Time limit (seconds) | 60 | Stop when this much time has passed |

The crawl ends as soon as any one limit is reached, or when there is nothing left to visit.

### Example

```
Starting URL: https://en.wikipedia.org/wiki/Hamster
Max depth [1]: 3
Max pages [1]: 100
Max links per page [10]: 5
Time limit (seconds) [60]: 20
```

Output (shortened):

```
Pages crawled: 54
Stop reason: TIME_LIMIT
Time elapsed: 21 seconds
Depth reached: 3

Top 10 keywords for https://en.wikipedia.org/wiki/Hamster:
1. keyword: hamsters, frequency: 96
2. keyword: hamster, frequency: 92
3. keyword: species, frequency: 33
4. keyword: dwarf, frequency: 24
5. keyword: also, frequency: 18
6. keyword: syrian, frequency: 17
7. keyword: genus, frequency: 13
8. keyword: chinese, frequency: 12
9. keyword: food, frequency: 11
10. keyword: phodopus, frequency: 10

Top 10 keywords for https://en.wikipedia.org/wiki/Rodent:
...
```

The stop reason is one of:

- `MAX_PAGES`: the page limit was reached
- `TIME_LIMIT`: the time limit was reached
- `MAX_DEPTH`: the pages at the maximum depth were reached and no further links were followed
- `QUEUE_EMPTY`: there were no more pages to visit

## Output

After the crawl the summary and the top 10 per page are printed to the terminal and saved to `crawlResults/crawlResult<yyyyMMdd-HHmmss>.txt`. The folder is created if it does not exist. Progress messages (`Visiting ...`, warnings about pages that could not be fetched) are written to the console through `java.util.logging` and are not part of the file.

## How it works

**Keywords.** For every page the article body is selected (`#mw-content-text .mw-parser-output`) and noise is removed (infobox, navigation boxes, citation markers, hatnotes, image captions, reference list). The remaining text is split into words, lowercased and stripped of surrounding punctuation. Very short words and stopwords (`src/main/resources/Stopwords.txt`) are dropped, the rest are counted, and the 10 most frequent are kept.

**Crawling.** The crawl is breadth-first: a queue holds the pages still to visit, and a set of visited URLs makes sure every URL is queued only once. Links are taken from the paragraph text of the article, so menus, navigation boxes and reference lists are not followed. A link is followed only if it points to an English Wikipedia article (no `File:`, `Help:`, `Category:` etc., no query strings), and a link to the page itself is ignored. A pause of 300 ms between requests keeps the load on Wikipedia low.

## Known limitations

- **English Wikipedia only.** The URL prefix and the stopword list are fixed. Supporting another language means deriving both from the start URL, which also changes the order in which `Main` wires the objects.
- **No input validation.** Text where a number is expected stops the program with an error, and the start URL is not checked or normalised.
- **Redirects are not detected.** Two URLs that redirect to the same article (e.g. `Genus` and `Genera`) are crawled as two pages and give identical results.
- **Topic drift.** Only the first N paragraph links of every page are followed, and these tend to be general terms (`Species`, `Latin`, `Science`), so at greater depth the crawl moves away from the original topic.
- **Some noise remains.** Table cells and bibliographies can add words such as `yes` or `isbn` to the counts, and list-heavy articles contain little running text.
- **Sequential and slow by design.** Pages are fetched one at a time, roughly three pages per second.
- **No automated tests yet.**

## Possible improvements

- Detect redirects using the final URL of a fetched page.
- Validate input and re-ask on invalid values.
- Support other Wikipedia languages.
- Unit tests for `UrlRules`, `Tokenizer` and `StopwordFilter`, and a `Crawler` test with a fake `PageSource`.
- Choose which links to follow by relevance instead of position.

