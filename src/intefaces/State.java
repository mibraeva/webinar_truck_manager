package intefaces;

import exceptions.TruckException;
import models.Truck;

public interface State {

    void startDriving(Truck truck) throws TruckException;
    void changeDriver(Truck truck) throws TruckException;
    void startRepair(Truck truck) throws TruckException;

}
