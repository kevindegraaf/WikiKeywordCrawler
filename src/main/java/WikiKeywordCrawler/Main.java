package WikiKeywordCrawler;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        PageFetcher pf = new PageFetcher();
        Parser par = new Parser();
        KeywordCounter kc = new KeywordCounter();
        StopwordFilter sf = new StopwordFilter();

        var kaas = pf.getUrl();
        var pinda = pf.getArticleElement(kaas);
        par.removeNoise(pinda);
        var text1 = par.getParagraphs(pinda);
        var split = kc.splitString(text1);
        var normalized = kc.normalizeWords(split);
        var filtered = sf.filter(normalized);
        var counted = kc.countWords(filtered);
        var top = kc.getTopTenKeywords(counted);

        kc.outputTopKeywords(top);
    }
}

//System.out.println()