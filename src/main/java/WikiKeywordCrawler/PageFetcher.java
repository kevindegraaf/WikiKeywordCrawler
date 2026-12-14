package WikiKeywordCrawler;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.Scanner;

public class PageFetcher {

    public Element getArticleElement(String url) throws IOException {

        Document doc = Jsoup.connect(url)
                .userAgent("DikkeWikiScraper/1.0 (testemail@test.nl)")
                .get();

        return doc.selectFirst("#mw-content-text .mw-parser-output");
    }

    public String getUrl() {

        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();

        System.out.println("User requested the following url: " + s);

        return s;
    }
}
