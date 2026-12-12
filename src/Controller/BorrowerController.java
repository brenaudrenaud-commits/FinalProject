package Controller;

import Model.Equipment;
import Model.EquipmentModel;
import Model.User;
import View.BorrowerView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class BorrowerController {

    private BorrowerView view;
    private EquipmentModel model;

    private static ArrayList<Equipment> checkedOutEquipment = new ArrayList<Equipment>();

    public static ArrayList<Equipment> getCheckedOutEquipment() {
        return checkedOutEquipment;
    }

    public BorrowerController(BorrowerView view, User user){
        this.view = view;
        this.model = new EquipmentModel();

        view.CheckoutTransactionActionListener(new CheckoutTransactionListener());
        view.ReturnEquipmentActionListener(new ReturnEquipmentListener());
        view.ViewAllCheckedOut(new ViewCheckedOutActionListener());

        view.setVisible(true);
    }

    //add function takes in equipment for now pass to model to add to array
    public void addEquipment (Equipment item){
        model.addEquipment(item);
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


}
