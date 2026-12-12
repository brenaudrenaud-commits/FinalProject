package Controller;

import Database.Database;
import Model.User;
import View.AdminPanel;
import View.BorrowerView;
import View.LoginPanel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginController {

    private LoginPanel view;

    public LoginController(LoginPanel view) {
        this.view = view;

        view.addActionListenerLogin(new LoginButtonListener());
    }

    private class LoginButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = view.getUsername();
            String password = view.getPassword();

            //TODO:
            // create a user by authenticating through the database
            // pass the user to the dashboard

            User user = Database.authenticate(username, password);

            if (user != null ){
                //showUserView(user);
                view.dispose();
            } else {
                System.out.println("invalid username or password");
            }

        }
    }

    private void showEquipmentView(User user) {
        //if check to see if user is admin or borrower
        if (!user.getIsAdmin()){
            BorrowerView eview = new BorrowerView();
            new BorrowerController(eview, user);
        } else {
            AdminPanel ap = new AdminPanel();
            AdminController ac = new AdminController(ap,user);
        }


        //gets rid of login view
        view.dispose();
    }

}
