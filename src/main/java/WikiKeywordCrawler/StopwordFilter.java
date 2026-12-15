package WikiKeywordCrawler;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class StopwordFilter {

    public List<String> filter(List<String> words) throws FileNotFoundException {
        List<String> stopwords = getStopwords();
        return words.stream().filter(word -> !stopwords.contains(word)).toList();
    }

    private List<String> getStopwords() throws FileNotFoundException {
        List<String> stopwords = new ArrayList<>();

        try(BufferedReader br = new BufferedReader(new FileReader("src/main/resources/Stopwords.txt"))) {
            String word = br.readLine();

            while (word != null) {
                stopwords.add(word);
                word = br.readLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return stopwords;
    }
}
