package com.polyakov.task3.entity;

import com.polyakov.task3.exception.CapacityException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Port {
  private static final Logger log = LogManager.getLogger();
  private static final String name = "Port";
  private static final int storageCapacity = 100;
  private int containersCount = 0;
  private static int piers = 5;
  private static Port port;
  private static final Lock lock = new ReentrantLock();
  private Port() {}
public static Port getInstance(){
    lock.lock();
    try{
      if(port != null){
        port = new Port();
      }
      return port;
    }finally {
      lock.unlock();
    }
}
  public int getPiers() {
    return piers;
  }

  public String getName() {
    return name;
  }

  public int getStorageCapacity() {
    return storageCapacity;
  }

  public int getContainersCount() {
    return containersCount;
  }
  public void loadContainersUp (int containersCount) throws CapacityException {
    if((getContainersCount() + containersCount) <= storageCapacity){
      this.containersCount += containersCount;
      log.info("{} containers were loaded up on the {}, containers count: {}, capacity: {}", containersCount, getName(), getContainersCount(), getStorageCapacity());
    }else {
      throw new CapacityException("Containers count for loading-up exceeds the capacity of the "+ getName());
    }
  }
  public void loadContainersOff(int containersCount) throws CapacityException{
    if(getContainersCount() >= containersCount){
      this.containersCount -= containersCount;
      log.info("{} containers were loaded off the {}, containers count: {}, capacity: {}", containersCount, getName(), getContainersCount(), getStorageCapacity());
    }
    else {
      throw new CapacityException("Containers count for loading-off exceeds the containers count on the " + getName());
    }
  }
  public boolean tryDock(){
    if(piers > 0){
      piers--;
      return true;
    }
    return false;
  }
  public void castOff(){
    piers++;
  }
  private class Builder{
    //TODO
  }
}
