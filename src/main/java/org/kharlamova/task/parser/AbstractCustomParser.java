package org.kharlamova.task.parser;


public abstract class AbstractCustomParser implements TextParser {
    protected TextParser nextParser;

    @Override
    public void setNextParser(TextParser nextParser) {
        this.nextParser = nextParser;
    }
}
