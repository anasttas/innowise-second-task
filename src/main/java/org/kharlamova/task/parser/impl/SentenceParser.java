package org.kharlamova.task.parser.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.kharlamova.task.entity.TextComponent;
import org.kharlamova.task.entity.impl.TextComponentType;
import org.kharlamova.task.entity.impl.TextComposite;
import org.kharlamova.task.parser.CustomParser;

public class SentenceParser extends CustomParser {
    private static final Logger logger = LogManager.getLogger();

    private static final String LEXEME_REGEX = "\\s+";

    @Override
    public TextComponent parse(String text) {
        TextComposite sentence = new TextComposite(TextComponentType.SENTENCE);

        String[] lexemes = text.split(LEXEME_REGEX);

        for (String lexemeStr : lexemes) {
            lexemeStr = lexemeStr.trim();

            if (!lexemeStr.isEmpty() && nextParser != null) {
                TextComponent lexeme = nextParser.parse(lexemeStr);

                sentence.add(lexeme);

                logger.info("The lexeme has been parsed: {}", lexeme.collect());
            }
        }

        return sentence;
    }
}
