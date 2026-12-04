import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class EquipmentView extends JFrame {

    private JButton checkoutTransaction;

    public EquipmentView(){
        checkoutTransaction = new JButton("Check Out Equipment");

        JPanel buttons = new JPanel();
        buttons.add(checkoutTransaction);

        add(buttons, BorderLayout.NORTH);

        pack();
    }

    public void CheckoutTransactionActionListener(ActionListener listener) {
        checkoutTransaction.addActionListener(listener);
    }

}
