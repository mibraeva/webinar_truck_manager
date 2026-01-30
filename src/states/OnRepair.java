package states;

import exceptions.TruckException;
import intefaces.State;
import models.Truck;

public class OnRepair implements State {
    @Override
    public void startDriving(Truck truck) throws TruckException {
        truck.setStateObj(new OnBase());
        truck.setState("OnBase");

//        truck.setStateObj(new OnRoute());
//        truck.setState("OnRoute");

    }
    @Override
    public void startRepair(Truck truck) throws TruckException {
        throw new TruckException("Грузовик уже в ремонте");

    }

    @Override
    public void changeDriver(Truck truck) throws TruckException {

        throw new TruckException("Невозможно сменить водителя");
    }


}
