package org.kharlamova.task.parser.impl;

import org.junit.jupiter.api.Test;
import org.kharlamova.task.entity.impl.TextComposite;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParagraphParserTest {
    @Test
    void parse_shouldSplitParagraphIntoSentences() {
        String PARAGRAPH_TEXT = "Hello world. This is a test! Another sentence?";

        ParagraphParser paragraphParser = new ParagraphParser();
        SentenceParser sentenceParser = new SentenceParser();
        LexemeParser lexemeParser = new LexemeParser();

        paragraphParser.setNextParser(sentenceParser);
        sentenceParser.setNextParser(lexemeParser);

        TextComposite result = (TextComposite) paragraphParser.parse(PARAGRAPH_TEXT);

        assertEquals(3, result.getChildren().size());
    }
}
