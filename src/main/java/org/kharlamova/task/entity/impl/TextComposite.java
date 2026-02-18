package org.kharlamova.task.entity.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.kharlamova.task.entity.TextComponent;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TextComposite implements TextComponent {
    private static final Logger logger = LogManager.getLogger();

    private final List<TextComponent> children = new ArrayList<>();;

    private final TextComponentType textComponentType;

    public TextComposite(TextComponentType textComponentType) {
        this.textComponentType = textComponentType;
    }

    public TextComponentType getTextComponentType() {
        return textComponentType;
    }

    public void add(TextComponent textComponent) {
        children.add(textComponent);
    }

    public List<TextComponent> getChildren() {
        return children;
    }

    public int countSymbols() {
        int count = 0;

        for (TextComponent component : children) {
            count += component.countSymbols();
        }

        logger.info("Symbols count: {}", count);

        return count;
    }

    @Override
    public String collect() {
        if (textComponentType == TextComponentType.LEXEME) {
            return children.stream()
                    .map(TextComponent::collect)
                    .collect(Collectors.joining());
        } else if (textComponentType == TextComponentType.SENTENCE) {
            return children.stream()
                    .map(TextComponent::collect)
                    .collect(Collectors.joining(" "));
        } else {
            return children.stream()
                    .map(TextComponent::collect)
                    .collect(Collectors.joining("\n"));
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TextComposite that = (TextComposite) o;
        return children.equals(that.children) && textComponentType == that.textComponentType;
    }

    @Override
    public int hashCode() {
        int result = children.hashCode();
        result = 31 * result + textComponentType.hashCode();
        return result;
    }
}
