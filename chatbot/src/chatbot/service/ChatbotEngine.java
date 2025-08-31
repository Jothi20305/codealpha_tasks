package chatbot.service;

import chatbot.kb.FAQStore;
import chatbot.model.Intent;
import chatbot.nlp.SimpleClassifier;
import chatbot.nlp.TextPreprocessor;

public class ChatbotEngine {
    private final TextPreprocessor pre = new TextPreprocessor();
    private final SimpleClassifier classifier = new SimpleClassifier(pre);
    private final FAQStore faq = new FAQStore(pre);

    public String respond(String user) {
        if (user == null || user.trim().isEmpty()) {
            return "Say something and I’ll help!";
        }

        Intent intent = classifier.classifyIntent(user);

        switch (intent) {
            case GREETING: return "Hello! How can I assist you today?";
            case GOODBYE:  return "Goodbye! Have a great day!";
            case THANKS:   return "You’re welcome! Anything else?";
            case HELP:     return "You can ask about AI, NLP, project setup, or the grade tracker.";
            case NAME:     return "I’m Nova, a Java-based chatbot. Nice to meet you!";
            case UNKNOWN:
            default:
                // Try FAQ similarity
                String ans = faq.bestMatch(user);
                return (ans != null) ? ans
                        : "I’m not sure yet. Could you rephrase or ask about AI, NLP, or your project?";
        }
    }

    // Expose for adding FAQs from UI if needed
    public void addFAQ(String q, String a) {
        faq.addFAQ(q, a);
    }
}
