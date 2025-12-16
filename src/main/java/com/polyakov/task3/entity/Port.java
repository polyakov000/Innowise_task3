package com.polyakov.task3.entity;

import com.polyakov.task3.exception.CapacityException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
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
  private static final Condition containersCondition = containersLock.newCondition();
  private static final Lock pierLock = new ReentrantLock();
  private static final Condition piersFree = pierLock.newCondition();
  private static final String name = "Port";
  private static final int storageCapacity = 100;
  private AtomicInteger containersCount = new AtomicInteger(0);
  private static final int pierCount = 3;
  private static List<Pier> piers = new ArrayList<>();
  private static Port port;

  private Port() {}
  public static Port getInstance(){
      if(port == null) {
        lock.lock();
        try {
          if (port == null) {
            port = new Port();
            log.info("Port is initialized");
            for(int i = 0; i<pierCount;i++) {
              piers.add(new Pier(i));
            }
          }
          return port;
        } finally {
          lock.unlock();
        }
      }
      return port;
  }
  public List<Pier> getPiers() {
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
      while ((getContainersCount().get() + containersCount) >= storageCapacity){
        containersCondition.await();
      }

      this.containersCount.getAndAdd(containersCount);
      containersCondition.signal();
      log.info("{} containers were loaded up on the {}, containers count: {}, capacity: {}", containersCount, getName(), getContainersCount(), getStorageCapacity());

    } catch (InterruptedException e) {
      throw new RuntimeException(e);
    } finally {
      containersLock.unlock();
    }
  }
  public void loadContainersOff(int containersCount) throws CapacityException{
    containersLock.lock();
    try {
      while (getContainersCount().get() <= containersCount){
        containersCondition.await();
      }

      this.containersCount.getAndAdd(-containersCount);
      containersCondition.signal();
      log.info("{} containers were loaded off the {}, containers count: {}, capacity: {}", containersCount, getName(), getContainersCount(), getStorageCapacity());

    } catch (InterruptedException e) {
      throw new RuntimeException(e);
    } finally {
      containersLock.unlock();
    }
  }
  public Pier dock() throws InterruptedException {
    pierLock.lock();
    try{
      while (piers.stream().noneMatch(Pier::isFree)){
        piersFree.await();
      }
      for (Pier pier: piers){
        if(pier.isFree()){
          pier.occupy();
          log.info("Pier {} occupied", pier.getId());
          return pier;
        }
      }
      return null;
    }finally {
      pierLock.unlock();
    }
  }
  public void castOff(Pier pier){
    pierLock.lock();
    try {
      pier.release();
      log.info("Pier {} released", pier.getId());
      piersFree.signal();
    }finally {
      pierLock.unlock();
    }
  }

}
