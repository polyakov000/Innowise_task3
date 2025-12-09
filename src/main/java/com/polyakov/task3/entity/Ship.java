package com.polyakov.task3.entity;

import com.polyakov.task3.exception.CapacityException;
import com.polyakov.task3.exception.PortRunOutOfThePiers;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Ship extends Thread{
  private static final Logger log = LogManager.getLogger();
  private String name;
  private int storageCapacity;
  private int containersCount;
  private ShipState state;
  private Port port;

  public Ship(String name, int storageCapacity, int containersCount) {
    this.name = name;
    this.storageCapacity = storageCapacity;
    this.containersCount = containersCount;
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
  public void loadContainersUp (int containersCount) throws CapacityException{
    if((this.containersCount + containersCount) <= storageCapacity && port.getContainersCount() >= containersCount){
      port.loadContainersOff(containersCount);
      this.containersCount += containersCount;
      log.info("{} containers were loaded up on the {}", containersCount, getName());
    }else {
      throw new CapacityException("Containers count for loading-up exceeds the capacity of the "+ getName());
    }
  }
  public void loadContainersOff(int containersCount) throws CapacityException{
    if(this.containersCount >= containersCount && (port.getContainersCount() + containersCount) <= port.getStorageCapacity()){
      port.loadContainersUp(containersCount);
      this.containersCount -= containersCount;
      log.info("{} containers were loaded off the {}", containersCount,getName());
    }
    else {
      throw new CapacityException("Containers count for loading-off exceeds the containers count on the " + getName());
    }
  }
  public void dock(Port port) throws PortRunOutOfThePiers {
    if(this.port == null){
      this.port = port;
      port.tryDock();
      state = ShipState.DOCKED;
      log.info("{} docked to the {}, free piers left: {}",this.getName(),port.getName(), port.getPiers());
    }else {
      throw new PortRunOutOfThePiers("Port has no free piers or ship is already docked");
    }
  }
  public void castOff(){
    if(state == ShipState.DOCKED && this.port != null){
      log.info("{} casted off the {}",getName(), port.getName());
      port.castOff();
      this.port = null;
      state = ShipState.SAILED;
    }else {
      log.error("{} cannot cast off because it's not docked", getName());
    }
  }

  @Override
  public void run() {
    if(port.tryDock()){
      state = ShipState.DOCKED;
      
    }
  }

  private class Builder{
    //todo
  }
}
