package com.polyakov.task3.exception;

public class PortRunOutOfThePiersException extends Exception{
  public PortRunOutOfThePiersException() {
  }

  public PortRunOutOfThePiersException(String message) {
    super(message);
  }

  public PortRunOutOfThePiersException(String message, Throwable cause) {
    super(message, cause);
  }

  public PortRunOutOfThePiersException(Throwable cause) {
    super(cause);
  }
}
