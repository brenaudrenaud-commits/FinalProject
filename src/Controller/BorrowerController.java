package Controller;

import Database.Database;
import Model.Equipment;
import Model.EquipmentModel;
import Model.User;
import View.BorrowerView;
import View.LoginPanel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class BorrowerController {

    //user authentiation
    private User user;
    private BorrowerView view;
    private EquipmentModel model;
    private Database database;

    private static ArrayList<Equipment> checkedOutEquipment = new ArrayList<Equipment>();

    public static ArrayList<Equipment> getCheckedOutEquipment() {
        return checkedOutEquipment;
    }

    public BorrowerController(BorrowerView view, User user){
        this.view = view;
        this.user = user;
        this.model = new EquipmentModel();

        view.CheckoutTransactionActionListener(new CheckoutTransactionListener());
        view.ReturnEquipmentActionListener(new ReturnEquipmentListener());
        view.ViewAllCheckedOut(new ViewAvailableActionListener());
        view.logoutButtonActionListener(new LogoutButtonListener());

        view.setVisible(true);
    }


    public void returnEquipment (String getName){
        model.returnEquipment(getName);
    }

    public void viewAvailable(String getName){
        model.viewAvailable();
    }

    private class CheckoutTransactionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            //get current user id in order to track transactions and show user specific checkouts
            int userId = user.getUserId();
            model.checkOutEquipment(view.getEquipmentEntry());
        }
    }

    private class ReturnEquipmentListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            model.returnEquipment(view.getEquipmentEntry());
        }
    }


    private class ViewAvailableActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e){
            model.viewAvailable();
        }
    }

    private class LogoutButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.dispose();
            LoginPanel loginView = new LoginPanel();
            new LoginController(loginView);
        }
    }

}
