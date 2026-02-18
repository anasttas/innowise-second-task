package org.kharlamova.task.parser.impl;

import org.junit.jupiter.api.Test;
import org.kharlamova.task.entity.TextComponent;
import org.kharlamova.task.entity.impl.TextComponentType;
import org.kharlamova.task.entity.impl.TextComposite;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class LexemeParserTest {
    private final LexemeParser parser = new LexemeParser();

    @Test
    void givenLexeme_whenParse_thenReturnSymbols() {
        String LEXEME_STRING = "Hello";

        TextComponent result = parser.parse(LEXEME_STRING);

        assertEquals("Hello", result.collect());
    }
}
