import Controller.EquipmentController;
import View.EquipmentView;

public class Main {
    public static void main(String[] args) {

        EquipmentView ev = new EquipmentView();

        EquipmentController ec = new EquipmentController(ev);
        //ec.addEquipment(new Equipment("computer"));
        //ec.addEquipment(new Equipment("drill"));
        //ec.addEquipment(new Equipment("shovel"));

    }
}