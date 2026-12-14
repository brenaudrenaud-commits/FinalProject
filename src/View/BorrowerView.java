package View;

import Controller.BorrowerController;
import Model.Equipment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class BorrowerView extends JFrame {

    private JPanel equipmentInput, buttonPanel;
    private JTextArea output;
    private JTextField equipmentEntry, expectedReturnDate;
    private JButton checkoutTransaction, returnTransaction, viewAllCheckedOut, logoutButton;

    public String getEquipmentEntry() {
        return equipmentEntry.getText();
    }

    public String getExpectedReturnDate(){
        return expectedReturnDate.getText();
    }

    public BorrowerView(){
        output = new JTextArea(12, 40);
        output.setEditable(false);

        buttonPanel = new JPanel();
        equipmentInput = new JPanel();
        //input panel for equipment
        equipmentEntry =  new JTextField(20);
        expectedReturnDate = new JTextField(10);

        checkoutTransaction = new JButton("Check Out Equipment");
        returnTransaction = new JButton("Return");
        viewAllCheckedOut = new JButton("See All Available Equipment");
        logoutButton = new JButton("Log Out");

        //buttons
        buttonPanel.add(checkoutTransaction);
        buttonPanel.add(returnTransaction);
        buttonPanel.add(viewAllCheckedOut);
        buttonPanel.add(logoutButton);

        //text fields
        equipmentInput.add(new JLabel("Equipment: "));
        equipmentInput.add(equipmentEntry);

        //expected return date
        equipmentInput.add(new JLabel("Ecpected Return Date (YYYY-MM-DD): "));
        equipmentInput.add(expectedReturnDate);

        //add to frame
        add(equipmentInput, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.NORTH);
        add(new JScrollPane(output), BorderLayout.SOUTH);

        pack();
    }

    public void CheckoutTransactionActionListener(ActionListener listener) {
        checkoutTransaction.addActionListener(listener);
    }

    public void ReturnTransactionActionListener(ActionListener listener){
        returnTransaction.addActionListener(listener);
    }

    public void ViewAllCheckedOut(ActionListener listener){
        viewAllCheckedOut.addActionListener(listener);
    }

    public void logoutButtonActionListener(ActionListener listener) {
        logoutButton.addActionListener(listener);
    }

    public void displayAvailable(ArrayList<Equipment> list) {
        output.setText("");

        for (Equipment item : list){
            output.append(" ID: " + item.equipmentId +" Name: " + item.getName() + "\n");
        }
    }
}
