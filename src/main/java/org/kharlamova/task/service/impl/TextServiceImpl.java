package org.kharlamova.task.service.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.kharlamova.task.entity.TextComponent;
import org.kharlamova.task.entity.impl.TextComposite;
import org.kharlamova.task.service.TextService;

import java.util.*;

public class TextServiceImpl implements TextService {
    private final static Logger logger = LogManager.getLogger();

    public Optional<Integer> maxSentencesWithSameWord(TextComposite text) {
        if (text == null || text.getChildren().isEmpty()) return Optional.of(0);

        List<TextComposite> sentences = new ArrayList<>();

        for (TextComponent paragraphComp : text.getChildren()) {
            TextComposite paragraph = (TextComposite) paragraphComp;
            for (TextComponent sentenceComp : paragraph.getChildren()) {
                sentences.add((TextComposite) sentenceComp);
            }
        }

        Map<String, Set<Integer>> wordToSentenceIndexes = new HashMap<>();

        for (int i = 0; i < sentences.size(); i++) {
            TextComposite sentence = sentences.get(i);
            Set<String> wordsInSentence = new HashSet<>();

            for (TextComponent lexemeComp : sentence.getChildren()) {
                String word = lexemeComp.collect().toLowerCase();
                wordsInSentence.add(word);
            }

            for (String word : wordsInSentence) {
                wordToSentenceIndexes.computeIfAbsent(word, k -> new HashSet<>()).add(i);
            }
        }

        int maxCount = 0;
        for (Set<Integer> indexes : wordToSentenceIndexes.values()) {
            maxCount = Math.max(maxCount, indexes.size());
        }

        return Optional.of(maxCount);
    }

    @Override
    public List<String> sentencesSortedByLexemes(TextComposite text) {
        List<TextComposite> sentences = new ArrayList<>();

        for (TextComponent paragraphComp : text.getChildren()) {
            TextComposite paragraph = (TextComposite) paragraphComp;
            for (TextComponent sentenceComp : paragraph.getChildren()) {
                sentences.add((TextComposite) sentenceComp);
            }
        }

        sentences.sort(Comparator.comparingInt(s -> s.getChildren().size()));

        List<String> sortedSentences = new ArrayList<>();

        for (TextComposite sentence : sentences) {
            sortedSentences.add(sentence.collect());
        }

        logger.info("Sentences sorted by lexemes: {}", sortedSentences);

        return sortedSentences;
    }

    @Override
    public void swapFirstLastLexemes(TextComposite text) {
        for (TextComponent paragraphComp : text.getChildren()) {
            TextComposite paragraph = (TextComposite) paragraphComp;

            for (TextComponent sentenceComp : paragraph.getChildren()) {
                TextComposite sentence = (TextComposite) sentenceComp;

                if (sentence.getChildren().size() > 1) {
                    int lastIndex = sentence.getChildren().size() - 1;

                    TextComponent first = sentence.getChildren().get(0);

                    TextComponent last = sentence.getChildren().get(lastIndex);

                    sentence.getChildren().set(0, last);

                    sentence.getChildren().set(lastIndex, first);
                }
            }
        }

        logger.info("The first and last lexemes were swapped");
    }
}
