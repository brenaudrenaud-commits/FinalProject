import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class EquipmentView extends JFrame {

    private JFrame jFrame;
    private JPanel equipmentInput, buttonPanel;
    private JTextField equipmentEntry;
    private JButton checkoutTransaction, returnEquipment;

    public String getEquipmentEntry() {
        return equipmentEntry.getText();
    }

    public EquipmentView(){
        jFrame = new JFrame();
        buttonPanel = new JPanel();
        equipmentInput = new JPanel();
        //input panel for equipment
        equipmentEntry =  new JTextField(20);

        checkoutTransaction = new JButton("Check Out Equipment");
        returnEquipment = new JButton("Return");

        buttonPanel.add(checkoutTransaction);
        buttonPanel.add(returnEquipment);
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

    //add text entry

    //getter for text entry



}
