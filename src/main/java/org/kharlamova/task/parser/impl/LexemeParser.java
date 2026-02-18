package org.kharlamova.task.parser.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.kharlamova.task.entity.TextComponent;
import org.kharlamova.task.entity.impl.SymbolLeaf;
import org.kharlamova.task.entity.impl.TextComponentType;
import org.kharlamova.task.entity.impl.TextComposite;
import org.kharlamova.task.parser.AbstractCustomParser;

public class LexemeParser extends AbstractCustomParser {
    private static final Logger logger = LogManager.getLogger();

    @Override
    public TextComponent parse(String text) {
        TextComposite lexeme = new TextComposite(TextComponentType.LEXEME);

        for (char c : text.toCharArray()) {
            SymbolLeaf symbol = new SymbolLeaf(c);

            lexeme.add(symbol);
        }

        logger.info("The lexeme has been parsed: {}", lexeme.collect());

        return lexeme;
    }
}
