package org.kharlamova.task.parser.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.kharlamova.task.entity.TextComponent;
import org.kharlamova.task.entity.impl.TextComponentType;
import org.kharlamova.task.entity.impl.TextComposite;
import org.kharlamova.task.parser.CustomParser;

public class ParagraphParser extends CustomParser {
    private static final Logger logger = LogManager.getLogger();

    private static final String SENTENCE_REGEX = "(?<=\\.|!|\\?)\\s+";

    @Override
    public TextComponent parse(String text) {
        TextComposite paragraph = new TextComposite(TextComponentType.PARAGRAPH);

        String[] sentences = text.split(SENTENCE_REGEX);

        for (String sentenceStr : sentences) {
            sentenceStr = sentenceStr.trim();

            if (!sentenceStr.isEmpty() && nextParser != null) {
                TextComponent sentence = nextParser.parse(sentenceStr);

                paragraph.add(sentence);

                logger.info("The sentence has been parsed: {}", sentence.collect());
            }
        }

        return paragraph;
    }
}
