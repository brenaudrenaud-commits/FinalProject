import Controller.BorrowerController;
import Controller.LoginController;
import Database.Database;
import View.BorrowerView;
import View.LoginPanel;

/*
documentation time: https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/time/LocalDateTime.html#getDayOfYear()
documentation SQLite foreign keys: https://sqlite.org/foreignkeys.html
https://www.sqlite.org/pragma.html#pragma_foreign_keys
 */

public class Main {
    public static void main(String[] args) {

        Database d = new Database();

//        d.insertEquipment("Drill", false, true, 2);
//        d.insertEquipment("Hammer", false, true, 3);
//        d.insertEquipment("Camera", false, true, 2);
//        d.insertEquipment("Computer", false, true, 2);
//        d.insertEquipment("Shovel", false, true, 2);

//        d.insertUser("Brendan", "Brendan06", "ADMIN", true);
//        d.insertUser("Quinn", "Quinn", "BORROWER", false);
//        d.insertUser("Adam", "Adam", "BORROWER", false);


        LoginPanel login = new LoginPanel();
        LoginController controller = new LoginController(login);


    }
}