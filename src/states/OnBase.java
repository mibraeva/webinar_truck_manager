package states;

import exceptions.TruckException;
import intefaces.State;
import models.Truck;

import java.util.Set;

public class OnBase implements State {
    @Override
    public void startDriving(Truck truck) throws TruckException {
        truck.setStateObj(new OnRoute());
        truck.setState("OnRoute");
        System.out.println("Успешно вышли на мартшрут");

    }

    @Override
    public void startRepair(Truck truck) throws TruckException {
        truck.setStateObj(new OnRoute());
        truck.setState("OnRepair");
        System.out.println("Успешно отправили в рейс");

    }

    @Override
    public void changeDriver(Truck truck) throws TruckException {


    }

}
