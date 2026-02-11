package org.kharlamova.task.reader.impl;

import org.junit.jupiter.api.Test;
import org.kharlamova.task.exception.CustomTextException;
import org.kharlamova.task.reader.CustomReader;

import static org.junit.jupiter.api.Assertions.*;

public class CustomReaderImplTest {
    private final CustomReader reader = new CustomReaderImpl();

    @Test
    void readLines_validFile_shouldReturnLines() throws CustomTextException {
        String fileName = "test.txt";
        String dirName = "src/test/resources/testdata";

        String text = reader.readFile(fileName, dirName);

        String content = "Hello\nWorld";

        assertEquals(content, text);
    }

    @Test
    void readLines_fileNotFound_shouldThrowException() {
        String fileName = "not_exist.txt";
        String dirName = "src/test/resources/testdata";

        assertThrows(
                CustomTextException.class,
                () -> reader.readFile(fileName, dirName)
        );
    }
}

