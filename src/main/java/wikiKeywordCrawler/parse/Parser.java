package wikiKeywordCrawler.parse;

import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

public class Parser {

    public Element selectArticle(Document page) {
        return page.selectFirst("#mw-content-text .mw-parser-output");
    }

    public void removeNoise(Element content) {
        if (content == null) {
            return;
        }

        content.select(".navbox, .infobox, .sidebar, .metadata, .toc, .thumb, .mw-editsection, "
                + ".reference, .reflist, .mw-references-wrap, .hatnote, .shortdescription, style, script, sup, figcaption").remove();
    }

    public String getArticleAsString(Element article) {
        return article.text();
    }
}
