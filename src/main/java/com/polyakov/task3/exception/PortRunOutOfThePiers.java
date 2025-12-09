package com.polyakov.task3.exception;

public class PortRunOutOfThePiers extends Exception{
  public PortRunOutOfThePiers() {
  }

  public PortRunOutOfThePiers(String message) {
    super(message);
  }

  public PortRunOutOfThePiers(String message, Throwable cause) {
    super(message, cause);
  }

  public PortRunOutOfThePiers(Throwable cause) {
    super(cause);
  }
}
