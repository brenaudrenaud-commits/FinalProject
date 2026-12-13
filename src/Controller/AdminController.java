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
        view.editEquipmentActionListener(new EditEquipmentListener());
        view.removeEquipmentActionListener(new RemoveEquipmentListener());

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

    //to edit equipment im keeping track of each item by id so we can change the name and still know which item were on
    private class EditEquipmentListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {
            int equipmentId = Integer.parseInt(view.getEditEquipmentInput());
            String updatedName = view.getUpdatedName();

            model.editEquipment(equipmentId, updatedName);
        }
    }

    //remove equipment
    private class RemoveEquipmentListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int equipmentId = Integer.parseInt(view.getEditEquipmentInput());

            model.removeEquipment(equipmentId);
        }
    }
}