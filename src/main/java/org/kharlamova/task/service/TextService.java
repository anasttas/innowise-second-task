package org.kharlamova.task.service;

import org.kharlamova.task.entity.impl.TextComposite;

import java.util.List;
import java.util.Optional;

public interface TextService {
    Optional<Integer> maxSentencesWithSameWord(TextComposite text);

    void swapFirstLastLexemes(TextComposite text);

    List<String> sentencesSortedByLexemes(TextComposite text);
}
