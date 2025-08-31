module chatbot {
    requires java.base;
    requires java.desktop;   // For Swing/JavaFX GUI
    // If using external NLP libraries, add them here
    // e.g., requires stanford.nlp;
    exports chatbot.model;
    exports chatbot.service;
    exports chatbot.ui;
}
