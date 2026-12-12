package Controller;

import Database.Database;
import Model.Equipment;
import Model.EquipmentModel;
import View.BorrowerView;
import View.LoginPanel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class BorrowerController {

    private BorrowerView view;
    private EquipmentModel model;
    private Database database;

    private static ArrayList<Equipment> checkedOutEquipment = new ArrayList<Equipment>();

    public static ArrayList<Equipment> getCheckedOutEquipment() {
        return checkedOutEquipment;
    }

    public BorrowerController(BorrowerView view){
        this.view = view;
        this.model = new EquipmentModel();

        view.CheckoutTransactionActionListener(new CheckoutTransactionListener());
        view.ReturnEquipmentActionListener(new ReturnEquipmentListener());
        view.ViewAllCheckedOut(new ViewCheckedOutActionListener());
        view.logoutButtonActionListener(new LogoutButtonListener());

        view.setVisible(true);
    }



    //add function takes in equipment for now pass to model to add to array
    public void insertEquipment (){
        model.insertEquipment();
    }

    public void returnEquipment (String getName){
        model.returnEquipment(getName);
    }

    public void viewCheckedOut(String getName){
        model.viewCheckedOut();
    }

    private class CheckoutTransactionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            model.checkOutEquipment(view.getEquipmentEntry());
        }
    }

    private class ReturnEquipmentListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            model.returnEquipment(view.getEquipmentEntry());
        }
    }


    private class ViewCheckedOutActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e){
            model.viewCheckedOut();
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
