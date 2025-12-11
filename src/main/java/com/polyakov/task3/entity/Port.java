package com.polyakov.task3.entity;

import com.polyakov.task3.exception.CapacityException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Port {
  private static final Logger log = LogManager.getLogger();
  private static final Lock lock = new ReentrantLock();
  private static final Lock containersLock = new ReentrantLock();
  private static final String name = "Port";
  private static final int storageCapacity = 100;
  private AtomicInteger containersCount = new AtomicInteger(0);
  private static int piers = 2;
  private static final Semaphore semaphore = new Semaphore(piers);
  private static Port port;

  private Port() {}
  public static Port getInstance(){
      if(port == null) {
        lock.lock();
        try {
          if (port == null) {
            port = new Port();
          }
          return port;
        } finally {
          lock.unlock();
        }
      }
      return port;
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

  public AtomicInteger getContainersCount() {
    return containersCount;
  }
  public void loadContainersUp (int containersCount) throws CapacityException {
    containersLock.lock();
    try {
      if ((getContainersCount().get() + containersCount) <= storageCapacity) {
        this.containersCount.getAndAdd(containersCount);
        log.info("{} containers were loaded up on the {}, containers count: {}, capacity: {}", containersCount, getName(), getContainersCount(), getStorageCapacity());
      } else {
        throw new CapacityException("Containers count for loading-up exceeds the capacity of the " + getName());
      }
    }finally {
      containersLock.unlock();
    }
  }
  public void loadContainersOff(int containersCount) throws CapacityException{
    containersLock.lock();
    try {
      if (getContainersCount().get() >= containersCount) {
        this.containersCount.getAndAdd(-containersCount);
        log.info("{} containers were loaded off the {}, containers count: {}, capacity: {}", containersCount, getName(), getContainersCount(), getStorageCapacity());
      } else {
        throw new CapacityException("Containers count for loading-off exceeds the containers count on the " + getName());
      }
    }finally {
      containersLock.unlock();
    }
  }
  public void dock() throws InterruptedException {
    semaphore.acquire();
  }
  public void castOff(){
    semaphore.release();
  }

}
