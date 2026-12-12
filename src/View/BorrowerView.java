package View;

import Controller.BorrowerController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class BorrowerView extends JFrame {

    private JPanel equipmentInput, buttonPanel;
    private JTextField equipmentEntry;
    private JButton checkoutTransaction, returnEquipment, viewAllCheckedOut, logoutButton;

    public String getEquipmentEntry() {
        return equipmentEntry.getText();
    }

    public BorrowerView(){
        buttonPanel = new JPanel();
        equipmentInput = new JPanel();
        //input panel for equipment
        equipmentEntry =  new JTextField(20);

        checkoutTransaction = new JButton("Check Out Equipment");
        returnEquipment = new JButton("Return");
        viewAllCheckedOut = new JButton("See All Checked Out Equipment");
        logoutButton = new JButton("Log Out");

        //buttons
        buttonPanel.add(checkoutTransaction);
        buttonPanel.add(returnEquipment);
        buttonPanel.add(viewAllCheckedOut);
        buttonPanel.add(logoutButton);

        //text fields
        equipmentInput.add(equipmentEntry);

        //add to frame
        add(equipmentInput, BorderLayout.SOUTH);
        add(buttonPanel, BorderLayout.NORTH);

        pack();
    }

    public void CheckoutTransactionActionListener(ActionListener listener) {
        checkoutTransaction.addActionListener(listener);
    }

    public void ReturnEquipmentActionListener(ActionListener listener){
        returnEquipment.addActionListener(listener);
    }


    public void ViewAllCheckedOut(ActionListener listener){
        viewAllCheckedOut.addActionListener(listener);
    }

    public void logoutButtonActionListener(ActionListener listener) {
        logoutButton.addActionListener(listener);
    }
}
