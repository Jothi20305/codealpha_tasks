package chatbot.kb;

import chatbot.nlp.TextPreprocessor;
import java.util.*;

public class FAQStore {
    public static class QA {
        public final String question;
        public final String answer;
        public QA(String q, String a) { this.question = q; this.answer = a; }
    }

    private final List<QA> data = new ArrayList<>();
    private final TextPreprocessor pre;

    public FAQStore(TextPreprocessor pre) {
        this.pre = pre;
        // === “Training data” – add your FAQs here ===
        data.add(new QA("what is your name", "I’m Nova, your Java chatbot assistant."));
        data.add(new QA("how to add student in grade tracker",
                "Open the app, enter name and grade, press Add. Use Summary for averages."));
        data.add(new QA("what is ai", "AI is the simulation of human intelligence in machines."));
        data.add(new QA("what is nlp", "NLP helps computers understand and generate human language."));
        data.add(new QA("how to run the project",
                "Compile with javac and run the GUI main class. In Eclipse: right-click → Run As → Java Application."));
        data.add(new QA("what languages do you support",
                "Right now I’m built in Java, but I can be extended to support more."));
        // =============================================
    }

    public String bestMatch(String userText) {
        var userTokens = pre.preprocess(userText);
        var userTF = pre.termFreq(userTokens);

        double best = 0;
        String bestAns = null;

        for (QA qa : data) {
            var qTokens = pre.preprocess(qa.question);
            var qTF = pre.termFreq(qTokens);
            double sim = pre.cosine(userTF, qTF);
            if (sim > best) {
                best = sim;
                bestAns = qa.answer;
            }
        }
        // Threshold to avoid bad matches
        return best >= 0.25 ? bestAns : null;
    }

    // For adding more QAs at runtime (optional)
    public void addFAQ(String q, String a) {
        data.add(new QA(q, a));
    }
}
