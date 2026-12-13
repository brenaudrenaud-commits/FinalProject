package Controller;

import Database.Database;
import Model.User;
import View.AdminPanel;
import View.BorrowerView;
import View.LoginPanel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginController {

    private Database database;
    private LoginPanel view;

    public LoginController(LoginPanel view) {
        this.view = view;
        this.database = new Database();

        view.addActionListenerLogin(new LoginButtonListener());
        view.createAccountActionListener(new CreateAccountListener());
    }

    //listener for create account button passing in new method create user from database
    //per requirmnet users cannot create admin account this can only create borrower account
    private class CreateAccountListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = view.getUsername();
            String password = view.getPassword();

            database.insertUser(username, password, "BORROWER", false);
        }
    }

    private class LoginButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = view.getUsername();
            String password = view.getPassword();

            User user = Database.authenticate(username, password);

            if (user != null ){
                showBorrowerView(user);
                view.dispose();
            } else {
                System.out.println("invalid username or password");
            }
        }
    }

    //pass in user to display current user
    private void showBorrowerView(User user) {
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
