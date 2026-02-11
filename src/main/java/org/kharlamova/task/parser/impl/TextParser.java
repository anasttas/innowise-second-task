package org.kharlamova.task.parser.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.kharlamova.task.entity.TextComponent;
import org.kharlamova.task.entity.impl.TextComponentType;
import org.kharlamova.task.entity.impl.TextComposite;
import org.kharlamova.task.parser.CustomParser;

public class TextParser extends CustomParser {
    private static final Logger logger = LogManager.getLogger();

    private static final String PARAGRAPH_REGEX = "\\n+";

    @Override
    public TextComponent parse(String text) {
        TextComposite textComposite = new TextComposite(TextComponentType.TEXT);

        String[] paragraphs = text.split(PARAGRAPH_REGEX);

        for (String paragraphStr : paragraphs) {
            paragraphStr = paragraphStr.trim();

            if (!paragraphStr.isEmpty() && nextParser != null) {
                TextComponent paragraph = nextParser.parse(paragraphStr);

                textComposite.add(paragraph);

                logger.info("The paragraph has been parsed: {}", paragraph.collect());
            }
        }

        return textComposite;
    }
}
