import Controller.BorrowerController;
import Controller.LoginController;
import Database.Database;
import View.BorrowerView;
import View.LoginPanel;

/*
documentation time: https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/time/LocalDateTime.html#getDayOfYear()
documentation SQLite foreign keys: https://sqlite.org/foreignkeys.html
https://www.sqlite.org/pragma.html#pragma_foreign_keys

FINAL USER STORIES
as an <admin> I want to <be able to add new equipment> so that I can <add new equipment into my existing equipment records>
as an <admin> I want to <be able to edit equipment> so that i can <edit exisiting equipment records>
as an <admin> I want to <view all equipment records> so that i can <see my inventory>
as an <admin> I want to <be able to remove equipment> so that I can < delete existing records>
as an <admin> i want to <maintain equipment availability> so that <customers can see available equipment>
as a <customer/borrower> i want to <view available equipment> so that i can <see what i could checkout>
as a <customer> i want to <checkout available equipment> so that < i can borrow equipment>
as a <customer> i want to <return my checked out equipment> so that <i am not stealing>
as an <admin> i want to <track checkout transactions> so that <i can see equipment checkedOut>
as an <admin> i want to <track chceckout transactions> so that < i can see date equipment was checked out>
as an <admin> i want to <track checkout transactions> so that < i can see expected return date>
as an <admin> i want to <log in with my permissions> so that < I can do admin activities(frist 4 user stories)>
as a <customer> i want to < log in with my permisisons> so that < i can do customer activities>


 */

public class Main {
    public static void main(String[] args) {

        Database d = new Database();

        //d.insertUser("admin", "admin", "ADMIN", true);

        LoginPanel login = new LoginPanel();
        LoginController controller = new LoginController(login);


    }
}