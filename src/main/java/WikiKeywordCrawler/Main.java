package WikiKeywordCrawler;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        PageFetcher pf = new PageFetcher();
        Parser par = new Parser();
        KeywordCounter kc = new KeywordCounter();

        var kaas = pf.getUrl();
        var pinda = pf.getArticleElement(kaas);
        par.removeNoise(pinda);
        var text1 = par.getParagraphs(pinda);
        var split = kc.splitString(text1);
        var normalized = kc.normalizeWords(split);

        System.out.println(kc.getTopTenKeywords(kc.countWords(normalized)));
    }
}

//System.out.println()