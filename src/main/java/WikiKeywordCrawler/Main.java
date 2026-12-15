package WikiKeywordCrawler;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        PageFetcher pf = new PageFetcher();
        Parser par = new Parser();
        KeywordCounter kc = new KeywordCounter();
        StopwordFilter sf = new StopwordFilter();

        var url = pf.getUrl();
        var article = pf.getArticleElement(url);

        par.removeNoise(article);

        var articleString = par.getArticleAsString(article);
        var split = kc.splitString(articleString);
        var normalized = kc.normalizeWords(split);
        var filtered = sf.filter(normalized);
        var counted = kc.countWords(filtered);
        var top = kc.getTopKeywords(counted);

        kc.outputTopKeywords(top);
    }
}