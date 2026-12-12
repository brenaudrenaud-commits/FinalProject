package Controller;

import Model.User;
import View.AdminPanel;
import View.LoginPanel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdminController {

    private AdminPanel view;
    private User user;

    public AdminController(AdminPanel view, User user) {
        this.view = view;
        this.user = user;

        view.logoutButtonActionListener(new LogoutButtonListener());

        //loadUsers(); TODO LATER
        view.setVisible(true);
    }

    //load users method todo

    private class LogoutButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.dispose();
            LoginPanel loginView = new LoginPanel();
            new LoginController(loginView);
        }
    }
}