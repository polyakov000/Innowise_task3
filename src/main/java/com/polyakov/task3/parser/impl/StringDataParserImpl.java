package com.polyakov.task3.parser.impl;

import com.polyakov.task3.entity.Ship;
import com.polyakov.task3.parser.StringDataParser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StringDataParserImpl implements StringDataParser {
  private static final Logger log = LogManager.getLogger();
  private static final String STRING_END_SYMBOL = ";";
  private static final String STRING_PARTS_SEPARATOR = ",";
  private static final String KEY_VALUE_DELIMITER = ":";
  @Override
  public List<Ship> parse(List<String> strings) {
    List<Ship> ships = new ArrayList<>();
    for(String string: strings){
      String formatedString = string.replace(STRING_END_SYMBOL,"");
      String[] parts = formatedString.split(STRING_PARTS_SEPARATOR);
      String name = null;
      int storageCapacity = 0;
      int containersCount = 0;
      int containersForLoadOff = 0;
      int containersForLoadUp = 0;

      for(String part: parts){
        String[] keyValue = part.strip().split(KEY_VALUE_DELIMITER);
        String key = keyValue[0].strip();
        String value = keyValue[1].strip();

        switch (key){
          case "Name":
            name = value;
            break;
          case "StorageCapacity":
            storageCapacity = Integer.parseInt(value);
            break;
          case "ContainersCount":
            containersCount = Integer.parseInt(value);
            break;
          case "ContainersForLoadOff":
            containersForLoadOff = Integer.parseInt(value);
            break;
          case "ContainersForLoadUp":
            containersForLoadUp = Integer.parseInt(value);
            break;
        }
      }
      Ship ship = new Ship(name,storageCapacity,containersCount,containersForLoadOff,containersForLoadUp);
      ships.add(ship);
    }
    log.info("Successfully parsed, ships count: {}",ships.size());
    return ships;
  }


}
