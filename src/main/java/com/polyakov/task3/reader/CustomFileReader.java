package com.polyakov.task3.reader;

import com.polyakov.task3.exception.CustomFileException;

import java.util.List;

public interface CustomFileReader {
  List<String> readFile(String filePath) throws CustomFileException;
}
