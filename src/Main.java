import Controller.EquipmentController;
import View.EquipmentView;
import View.LoginPanel;

public class Main {
    public static void main(String[] args) {

        LoginPanel login = new LoginPanel();

        EquipmentView ev = new EquipmentView();

        EquipmentController ec = new EquipmentController(ev);
        //ec.addEquipment(new Equipment("computer"));
        //ec.addEquipment(new Equipment("drill"));
        //ec.addEquipment(new Equipment("shovel"));

    }
}