package org.kharlamova.task.parser;


public abstract class CustomParser implements TextParser {
    protected TextParser nextParser;

    @Override
    public void setNextParser(TextParser nextParser) {
        this.nextParser = nextParser;
    }
}
