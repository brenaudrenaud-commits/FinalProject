package View;

import Controller.BorrowerController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class BorrowerView extends JFrame {

    private JPanel equipmentInput, buttonPanel;
    private JTextField equipmentEntry, expectedReturnDate;
    private JButton checkoutTransaction, returnEquipment, viewAllCheckedOut, logoutButton;

    public String getEquipmentEntry() {
        return equipmentEntry.getText();
    }

    public String getExpectedReturnDate(){
        return expectedReturnDate.getText();
    }

    public BorrowerView(){
        buttonPanel = new JPanel();
        equipmentInput = new JPanel();
        //input panel for equipment
        equipmentEntry =  new JTextField(20);
        expectedReturnDate = new JTextField(10);

        checkoutTransaction = new JButton("Check Out Equipment");
        returnEquipment = new JButton("Return");
        viewAllCheckedOut = new JButton("See All Available Equipment");
        logoutButton = new JButton("Log Out");

        //buttons
        buttonPanel.add(checkoutTransaction);
        buttonPanel.add(returnEquipment);
        buttonPanel.add(viewAllCheckedOut);
        buttonPanel.add(logoutButton);

        //text fields
        equipmentInput.add(new JLabel("Equipment: "));
        equipmentInput.add(equipmentEntry);

        //expected return date
        equipmentInput.add(new JLabel("Ecpected Return Date (YYYY-MM-DD): "));
        equipmentInput.add(expectedReturnDate);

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
