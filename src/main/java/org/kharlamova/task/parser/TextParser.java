package org.kharlamova.task.parser;

import org.kharlamova.task.entity.TextComponent;

public interface TextParser {
    void setNextParser(TextParser nextParser);

    TextComponent parse(String text);
}
