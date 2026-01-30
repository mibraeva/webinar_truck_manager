
import models.Truck;
import states.OnRoute;
import util.FileUtil;



public class Main {
    public static void main(String[] args) {

        Truck[] trucks = FileUtil.readFile();

        Truck truck = trucks[0];
        truck.setStateObj(new OnRoute());
        truck.startDriving();
        truck.changeDriver();
        truck.startRepair();


        FileUtil.writeFile(trucks);








    }
}