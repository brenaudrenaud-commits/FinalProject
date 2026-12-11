package Controller;

import Database.Database;
import Model.User;
import View.DashboardPanel;
import View.LoginPanel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class DashboardController {

    private DashboardPanel view;
    private User user;

    public DashboardController(DashboardPanel view, User user) {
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