package org.kharlamova.task.parser.impl;

import org.junit.jupiter.api.Test;
import org.kharlamova.task.entity.impl.TextComposite;

import static org.junit.jupiter.api.Assertions.*;

public class TextParserTest {
    @Test
    void parse_shouldSplitTextIntoParagraphs() {
        String TEXT = """
            First paragraph.
            Second paragraph.

            Third paragraph.
            Fourth paragraph.
            Fifth paragraph.
            """;

        TextParser textParser = new TextParser();
        ParagraphParser paragraphParser = new ParagraphParser();
        SentenceParser sentenceParser = new SentenceParser();
        LexemeParser lexemeParser = new LexemeParser();

        textParser.setNextParser(paragraphParser);
        paragraphParser.setNextParser(sentenceParser);
        sentenceParser.setNextParser(lexemeParser);

        TextComposite result = (TextComposite) textParser.parse(TEXT);

        assertEquals(5, result.getChildren().size());
    }
}
