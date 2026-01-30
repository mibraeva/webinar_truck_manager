package models;

import exceptions.TruckException;
import intefaces.State;

public class Truck {

    private int id;
    private String name;
    private String driver;
    private String state;
    private  transient State stateObj;

    public void changeDriver() {
        try{
            stateObj.changeDriver(this);
        } catch (TruckException e) {
            System.out.println(e.getMessage());
        }
    }

    public void startDriving() {
        try{
            stateObj.startDriving(this);
        } catch (TruckException e) {
            System.out.println(e.getMessage());
        }
    }

    public void startRepair() {
        try{
            stateObj.startRepair(this);
        } catch (TruckException e) {
            System.out.println(e.getMessage());
        }
    }




    @Override
    public String toString() {
        return "Truck{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", driver='" + driver + '\'' +
                ", state='" + state;
    }

    public State getStateObj() {
        return stateObj;
    }

    public void setStateObj(State stateObj) {
        this.stateObj = stateObj;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }
}
