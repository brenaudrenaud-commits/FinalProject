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

//        d.insertEquipment("drill", false, true, 2);
//        d.insertEquipment("hammer", false, true, 3);
//        d.insertEquipment("camera", false, true, 2);
//        d.insertEquipment("computer", false, true, 2);
//        d.insertEquipment("shovel", false, true, 2);
//
//        d.insertUser("brendan", "brendan", "ADMIN", true);
//        d.insertUser("quinn", "quinn", "BORROWER", false);
//        d.insertUser("adam", "adam", "BORROWER", false);
          //d.insertUser("a", "a", "BORROWER", false);


        LoginPanel login = new LoginPanel();
        LoginController controller = new LoginController(login);


    }
}