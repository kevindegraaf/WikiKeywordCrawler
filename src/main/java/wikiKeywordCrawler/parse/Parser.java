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

        content.select(".infobox, .sidebar, .navbox, .metadata, .mw-editsection, .reference, .mw-references-wrap, .reflist, .toc, .thumb, style, script").remove();
    }

    public String getArticleAsString(Element elements) {
        StringBuilder sb = new StringBuilder();

        for(var p : elements.select("p, li")) {
            sb.append(p.text()).append(" ");
        }

        return sb.toString();
    }
}
