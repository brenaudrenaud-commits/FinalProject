package Controller;

import Model.Equipment;
import Model.EquipmentModel;
import Model.User;
import View.AdminPanel;
import View.LoginPanel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class AdminController {

    private AdminPanel view;
    private User user;
    private EquipmentModel model;

    public AdminController(AdminPanel view, User user) {
        this.view = view;
        this.user = user;
        this.model = new EquipmentModel();

        view.logoutButtonActionListener(new LogoutButtonListener());
        view.addEquipmentActionListener(new AddEquipmentListener());
        view.viewAllEquipmentActionListener(new ViewAllEquipmentListener());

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

    private class AddEquipmentListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            Equipment item = new Equipment(view.getEquipmentEntry());
            model.insertEquipment(item);
        }
    }

    private class ViewAllEquipmentListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {
            ArrayList<Equipment> list = model.viewAllEquipment();
            view.displayAllEquipment(list);
        }
    }
}