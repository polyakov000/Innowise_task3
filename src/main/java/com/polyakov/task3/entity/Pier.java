package com.polyakov.task3.entity;

public class Pier {
  private int id;
  private boolean isFree = true;
  public Pier(int id){
    this.id = id;
  }
  public void occupy(){
    isFree = false;
  }
  public void release(){
    isFree = true;
  }

}
