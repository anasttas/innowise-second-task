package org.kharlamova.task.reader;

import org.kharlamova.task.exception.CustomTextException;

public interface CustomReader {
    String readFile(String fileName, String dirName) throws CustomTextException;
}
