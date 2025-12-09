package com.polyakov.task3.exception;

public class CapacityException extends Exception{
  public CapacityException() {
  }

  public CapacityException(String message) {
    super(message);
  }

  public CapacityException(String message, Throwable cause) {
    super(message, cause);
  }

  public CapacityException(Throwable cause) {
    super(cause);
  }
}
