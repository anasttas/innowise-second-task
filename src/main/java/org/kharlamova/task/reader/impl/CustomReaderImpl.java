package org.kharlamova.task.reader.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.kharlamova.task.exception.CustomTextException;
import org.kharlamova.task.reader.CustomReader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CustomReaderImpl implements CustomReader {
    private final static Logger logger = LogManager.getLogger();

    @Override
    public String readFile(String fileName, String dirName) throws CustomTextException {

        try {
            Path path = FileSystems.getDefault().getPath(dirName, fileName);

            List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);

            String text = String.join("\n", lines);

            logger.info("File read successfully. Lines count: {}", lines.size());

            return text;

        } catch (IOException e) {
            logger.error("Error reading file: {}", fileName, e);

            throw new CustomTextException("Error reading file " + fileName + e);
        }
    }

}
