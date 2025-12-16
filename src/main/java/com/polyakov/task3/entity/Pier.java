package com.polyakov.task3.entity;

public class Pier {
  private int id;
  private boolean isFree = true;
  public Pier(int id){
    this.id = id;
  }

  public int getId() {
    return id;
  }

  public boolean isFree() {
    return isFree;
  }

  public void setId(int id) {
    this.id = id;
  }

  public void setFree(boolean free) {
    isFree = free;
  }

  public void occupy(){
    isFree = false;
  }
  public void release(){
    isFree = true;
  }

}
