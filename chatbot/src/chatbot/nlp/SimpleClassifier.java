package chatbot.nlp;

import chatbot.model.Intent;
import java.util.*;

public class SimpleClassifier {
    private final TextPreprocessor pre;

    // keyword sets for rule-based intents
    private final Set<String> greet = new HashSet<>(Arrays.asList("hi","hello","hey","yo","morning","evening"));
    private final Set<String> bye   = new HashSet<>(Arrays.asList("bye","goodbye","see","later","quit","exit"));
    private final Set<String> thx   = new HashSet<>(Arrays.asList("thanks","thank","ty","thx","appreciate"));
    private final Set<String> help  = new HashSet<>(Arrays.asList("help","how","guide","instructions"));
    private final Set<String> name  = new HashSet<>(Arrays.asList("name","who","you"));

    public SimpleClassifier(TextPreprocessor pre) {
        this.pre = pre;
    }

    public Intent classifyIntent(String text) {
        List<String> toks = pre.preprocess(text);
        if (containsAny(toks, greet)) return Intent.GREETING;
        if (containsAny(toks, bye))   return Intent.GOODBYE;
        if (containsAny(toks, thx))   return Intent.THANKS;
        if (containsAny(toks, help))  return Intent.HELP;
        if (containsAny(toks, name))  return Intent.NAME;
        return Intent.UNKNOWN;
    }

    private boolean containsAny(List<String> toks, Set<String> bag) {
        for (String t : toks) if (bag.contains(t)) return true;
        return false;
    }
}
