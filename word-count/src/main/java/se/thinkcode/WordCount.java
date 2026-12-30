package se.thinkcode;

public class WordCount {
    public int countWords(String sentence) {
        if (sentence.isBlank()) {
            return 0;
        }

        return sentence.trim().split("\\s+").length;
    }
}
