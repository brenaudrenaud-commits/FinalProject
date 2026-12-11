package View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class EquipmentView extends JFrame {

    private JPanel equipmentInput, buttonPanel;
    private JTextField equipmentEntry;
    private JButton checkoutTransaction, returnEquipment, viewAllCheckedOut;

    public String getEquipmentEntry() {
        return equipmentEntry.getText();
    }

    public EquipmentView(){
        buttonPanel = new JPanel();
        equipmentInput = new JPanel();
        //input panel for equipment
        equipmentEntry =  new JTextField(20);

        checkoutTransaction = new JButton("Check Out Equipment");
        returnEquipment = new JButton("Return");
        viewAllCheckedOut = new JButton("See All Checked Out Equipment");

        //buttons
        buttonPanel.add(checkoutTransaction);
        buttonPanel.add(returnEquipment);
        buttonPanel.add(viewAllCheckedOut);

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


}
