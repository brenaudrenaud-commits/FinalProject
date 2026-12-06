import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class EquipmentView extends JFrame {

    private JButton checkoutTransaction;
    private JButton returnEquipment;

    public EquipmentView(){
        checkoutTransaction = new JButton("Check Out Equipment");
        returnEquipment = new JButton("Return");

        JPanel buttons = new JPanel();
        buttons.add(checkoutTransaction);
        buttons.add(returnEquipment);

        add(buttons, BorderLayout.NORTH);

        pack();
    }

    public void CheckoutTransactionActionListener(ActionListener listener) {
        checkoutTransaction.addActionListener(listener);
    }

    public void ReturnEquipmentActionListener(ActionListener listener){
        returnEquipment.addActionListener(listener);
    }



}
