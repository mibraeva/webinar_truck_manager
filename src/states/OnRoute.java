package states;

import exceptions.TruckException;
import intefaces.State;
import models.Truck;

public class OnRoute implements State {
    @Override
    public void startDriving(Truck truck) throws TruckException {
        throw new TruckException("Грузовик уже в пути");

    }

    @Override
    public void startRepair(Truck truck) {

        truck.setStateObj(new OnRepair());
        truck.setState("OnRepair");
        System.out.println("Грузовик отправлен в ремонт");
    }


    @Override
    public void changeDriver(Truck truck) throws TruckException {

        throw new TruckException("Грузовик в пути, невозможно сменить водителя");
    }
}
