package WikiKeywordCrawler;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class StopwordFilter {

    public List<String> filter(List<String> words) {
        List<String> stopwords = getStopwordsFromFile();
        return words.stream().filter(word -> !stopwords.contains(word)).toList();
    }

    private List<String> getStopwordsFromFile() {
        List<String> stopwords = new ArrayList<>();

        try (InputStream in = StopwordFilter.class.getResourceAsStream("/Stopwords.txt")) {
            if (in == null) {
                throw new IllegalStateException("Stopwords.txt not found on classpath");
            }

            try (BufferedReader br = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
                String word;
                while ((word = br.readLine()) != null) {
                    word = word.trim();
                    if (!word.isEmpty()) {
                        stopwords.add(word);
                    }
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return stopwords;
    }
}
