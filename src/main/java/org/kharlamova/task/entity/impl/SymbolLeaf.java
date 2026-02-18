package org.kharlamova.task.entity.impl;

import org.kharlamova.task.entity.TextComponent;

public class SymbolLeaf implements TextComponent {
    private final char symbol;

    public SymbolLeaf(char symbol) {
        this.symbol = symbol;
    }

    @Override
    public String collect() {
        return String.valueOf(symbol);
    }

    @Override
    public int countSymbols() {
        return 1;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SymbolLeaf that = (SymbolLeaf) o;
        return symbol == that.symbol;
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + symbol;
        return result;
    }
}
