package org.kharlamova.task.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.kharlamova.task.entity.impl.TextComposite;
import org.kharlamova.task.parser.impl.LexemeParser;
import org.kharlamova.task.parser.impl.ParagraphParser;
import org.kharlamova.task.parser.impl.SentenceParser;
import org.kharlamova.task.parser.impl.TextParser;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TextServiceImplTest {
    private TextServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new TextServiceImpl();
    }

    private TextComposite parse(String text) {
        TextParser textParser = new TextParser();
        ParagraphParser paragraphParser = new ParagraphParser();
        SentenceParser sentenceParser = new SentenceParser();
        LexemeParser lexemeParser = new LexemeParser();

        textParser.setNextParser(paragraphParser);
        paragraphParser.setNextParser(sentenceParser);
        sentenceParser.setNextParser(lexemeParser);

        return (TextComposite) textParser.parse(text);
    }

    @Test
    void testMaxSentencesWithSameWord() {
        String input = "Same word here. Same word again. Same.";
        TextComposite root = parse(input);

        Optional<Integer> result = service.maxSentencesWithSameWord(root);

        assertEquals(2, result.get());
    }

    @Test
    void testSentencesSortedByLexemes() {
        String input = "One two three. Four five. Six.";
        TextComposite root = parse(input);

        List<String> sorted = service.sentencesSortedByLexemes(root);

        assertEquals(List.of("Six.", "Four five.", "One two three."), sorted);
    }

    @Test
    void testSwapFirstLastLexemes() {
        String input = "Hello world from Java. One two three.";
        TextComposite root = parse(input);

        service.swapFirstLastLexemes(root);

        List<String> sentences = service.sentencesSortedByLexemes(root);

        assertEquals("three. two One", sentences.get(0));
        assertEquals("Java. world from Hello", sentences.get(1));
    }
}
