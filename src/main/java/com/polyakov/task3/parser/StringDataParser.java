package com.polyakov.task3.parser;

import com.polyakov.task3.entity.Ship;

import java.util.List;

public interface StringDataParser {
  List<Ship> parse(List<String> fileData);
}
