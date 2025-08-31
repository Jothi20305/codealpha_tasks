package chatbot.nlp;

import java.util.*;
import java.util.regex.*;

public class TextPreprocessor {
    private static final Set<String> STOP_WORDS = new HashSet<>(Arrays.asList(
        "a","an","the","is","are","am","i","you","he","she","it","we","they",
        "to","for","of","in","on","at","and","or","but","this","that","with",
        "me","my","your","yours","our","ours","their","them","be","as","by"
    ));

    private static final Pattern TOKENIZER = Pattern.compile("[a-z0-9]+");

    public List<String> preprocess(String text) {
        text = text == null ? "" : text.toLowerCase(Locale.ROOT);
        Matcher m = TOKENIZER.matcher(text);
        List<String> tokens = new ArrayList<>();
        while (m.find()) {
            String t = m.group();
            if (!STOP_WORDS.contains(t)) {
                tokens.add(stem(t));
            }
        }
        return tokens;
    }

    // Very light “stemmer” (just trims some common suffixes)
    private String stem(String w) {
        if (w.endsWith("ing") && w.length() > 4) return w.substring(0, w.length()-3);
        if (w.endsWith("ed")  && w.length() > 3) return w.substring(0, w.length()-2);
        if (w.endsWith("es")  && w.length() > 3) return w.substring(0, w.length()-2);
        if (w.endsWith("s")   && w.length() > 3) return w.substring(0, w.length()-1);
        return w;
    }

    // Build term frequency map
    public Map<String, Integer> termFreq(List<String> tokens) {
        Map<String, Integer> tf = new HashMap<>();
        for (String t : tokens) tf.put(t, tf.getOrDefault(t, 0) + 1);
        return tf;
    }

    // Cosine similarity on TF vectors (no IDF to keep it simple)
    public double cosine(Map<String, Integer> a, Map<String, Integer> b) {
        if (a.isEmpty() || b.isEmpty()) return 0.0;
        Set<String> vocab = new HashSet<>();
        vocab.addAll(a.keySet());
        vocab.addAll(b.keySet());

        double dot = 0, na = 0, nb = 0;
        for (String v : vocab) {
            int av = a.getOrDefault(v, 0);
            int bv = b.getOrDefault(v, 0);
            dot += av * bv;
            na  += av * av;
            nb  += bv * bv;
        }
        double denom = Math.sqrt(na) * Math.sqrt(nb);
        return denom == 0 ? 0 : dot / denom;
    }
}
