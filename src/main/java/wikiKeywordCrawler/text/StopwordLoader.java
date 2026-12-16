package wikiKeywordCrawler.text;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

public class StopwordLoader {

    public Set<String> load(String filename) {
        Set<String> stopwords = new HashSet<>();

        try (InputStream in = StopwordLoader.class.getResourceAsStream(filename)) {
            if (in == null) {
                throw new IllegalStateException(filename + " not found on classpath");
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
