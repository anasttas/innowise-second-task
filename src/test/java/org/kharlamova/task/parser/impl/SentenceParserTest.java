package org.kharlamova.task.parser.impl;

import org.junit.jupiter.api.Test;
import org.kharlamova.task.entity.impl.TextComposite;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SentenceParserTest {
    @Test
    void parse_shouldSplitSentencesIntoLexemes() {
        String LEXEME_TEXT = "Hello world.";

        SentenceParser sentenceParser = new SentenceParser();
        LexemeParser lexemeParser = new LexemeParser();

        sentenceParser.setNextParser(lexemeParser);

        TextComposite result = (TextComposite) sentenceParser.parse(LEXEME_TEXT);

        assertEquals(2, result.getChildren().size());
    }
}
