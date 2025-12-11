package com.polyakov.task3.entity;

import com.polyakov.task3.exception.CapacityException;
import com.polyakov.task3.exception.PortRunOutOfThePiersException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.TimeUnit;

public class Ship extends Thread{
  private static final Logger log = LogManager.getLogger();
  private String name;
  private int storageCapacity;
  private int containersCount;
  private int containersForLoadOff;
  private int containersForLoadUp;
  private ShipState state;

  public Ship(String name, int storageCapacity, int containersCount, int containersForLoadOff, int containersForLoadUp) {
    this.name = name;
    this.storageCapacity = storageCapacity;
    this.containersCount = containersCount;
    this.containersForLoadOff = containersForLoadOff;
    this.containersForLoadUp = containersForLoadUp;
  }

  public String getShipName() {
    return name;
  }

  public int getStorageCapacity() {
    return storageCapacity;
  }

  public int getContainersCount() {
    return containersCount;
  }
  public void setContainersForLoadOff(int containersForLoadOff) {
    this.containersForLoadOff = containersForLoadOff;
  }

  public void setContainersForLoadUp(int getContainersForLoadUp) {
    this.containersForLoadUp = getContainersForLoadUp;
  }
  private void loadContainersUp (int containersCount) throws CapacityException{
    Port port = Port.getInstance();
    if((this.containersCount + containersCount) <= storageCapacity && port.getContainersCount().get() >= containersCount){
      this.containersCount += containersCount;
      log.info("{} containers were loaded up on the {}", containersCount, getShipName());
      port.loadContainersOff(containersCount);
    }else {
      log.error("{} cannot load up {} containers, cause port has only {} containers", getShipName(),containersCount,port.getContainersCount());
      throw new CapacityException("Containers count for loading-up exceeds the capacity of the " + getShipName());
    }
  }
  private void loadContainersOff(int containersCount) throws CapacityException{
    Port port = Port.getInstance();
    if(this.containersCount >= containersCount && (port.getContainersCount().get() + containersCount) <= port.getStorageCapacity()){
      this.containersCount -= containersCount;
      log.info("{} containers were loaded off the {}", containersCount,getShipName());
      port.loadContainersUp(containersCount);
    }
    else {
      log.error("{} cannot load off {} containers, cause port already has {} containers", getShipName(),containersCount,port.getContainersCount());
      throw new CapacityException("Containers count for loading-off exceeds the containers count on the " + getShipName());
    }
  }
  private void dock() throws PortRunOutOfThePiersException {
    Port port = Port.getInstance();
    try {
        port.dock();
        state = ShipState.DOCKED;
        log.info("{} docked to the {}", getShipName(), port.getName());
      } catch (InterruptedException e){
      throw new RuntimeException(e);
    }
  }
  private void castOff(){
    Port port = Port.getInstance();
    if(state == ShipState.DOCKED){
      log.info("{} casted off the {}",getShipName(), port.getName());
      port.castOff();
      state = ShipState.SAILED;
    }else {
      log.error("{} cannot cast off because it's not docked", getShipName());
    }
  }

  @Override
  public void run() {
      try {
        dock();
        TimeUnit.SECONDS.sleep(10);
        loadContainersOff(containersForLoadOff);
        TimeUnit.SECONDS.sleep(10);
        loadContainersUp(containersForLoadUp);
        castOff();
      }catch (PortRunOutOfThePiersException | CapacityException e){
        e.getMessage();
      } catch (InterruptedException e) {
        throw new RuntimeException(e);
      }
  }

  private class Builder{
    //todo
  }
}
