package com.polyakov.task3;

import com.polyakov.task3.entity.Ship;
import com.polyakov.task3.exception.CustomFileException;
import com.polyakov.task3.parser.StringDataParser;
import com.polyakov.task3.parser.impl.StringDataParserImpl;
import com.polyakov.task3.reader.CustomFileReader;
import com.polyakov.task3.reader.impl.CustomFileReaderImpl;

import java.util.ArrayList;
import java.util.List;

public class Main {
  public static final void main(String[] args ){
    String filePath = "data/shipsInput.txt";
    CustomFileReader customFileReader = new CustomFileReaderImpl();
    List<String> strings = new ArrayList<>();
    try {
      strings = customFileReader.readFile(filePath);
    }catch (CustomFileException e){
      e.getMessage();
    }
    StringDataParser stringDataParser = new StringDataParserImpl();
    List<Ship> ships = stringDataParser.parse(strings);
    for(Ship ship : ships){
      ship.start();
    }
  }
}
