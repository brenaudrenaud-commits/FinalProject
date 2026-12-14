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
    private Equipment equipment;

    private static ArrayList<Equipment> checkedOutEquipment = new ArrayList<Equipment>();

    public static ArrayList<Equipment> getCheckedOutEquipment() {
        return checkedOutEquipment;
    }

    public BorrowerController(BorrowerView view, User user){
        this.view = view;
        this.user = user;
        this.model = new EquipmentModel();

        view.CheckoutTransactionActionListener(new CheckoutTransactionListener());
        //view.ReturnEquipmentActionListener(new ReturnEquipmentListener());
        view.ReturnTransactionActionListener(new ReturnTransactionListener());
        view.ViewAllCheckedOut(new ViewAvailableActionListener());
        view.logoutButtonActionListener(new LogoutButtonListener());

        view.setVisible(true);
    }


    private class ReturnTransactionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String equipmentName = view.getEquipmentEntry();
            int userId = user.getUserId();

            model.returnTransaction(equipmentName, userId);
        }
    }

    private class CheckoutTransactionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            //get current user id in order to track transactions and show user specific checkouts
            int userId = user.getUserId();
            //name of equipment to stay on same page as user id
            String equipmentName = view.getEquipmentEntry();
            //grab expected return date each checkout transaction
            String expectedReturnDate = view.getExpectedReturnDate();

            //update model call to take in equipment name userId and expected return date for each transaction
            //model.checkOutEquipment(view.getEquipmentEntry());
            model.checkOutEquipment(equipmentName, userId, expectedReturnDate);
        }
    }

    private class ViewAvailableActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e){
            ArrayList<Equipment> list = model.viewAvailable();
            view.displayAvailable(list);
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
