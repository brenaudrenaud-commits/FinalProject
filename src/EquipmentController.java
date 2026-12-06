import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EquipmentController {

    private EquipmentView view;

    public EquipmentController(EquipmentView view){
        this.view = view;

        view.CheckoutTransactionActionListener(new CheckoutTransactionListener());
        view.ReturnEquipmentActionListener(new ReturnEquipmentListener());

        view.setVisible(true);
    }

    private class CheckoutTransactionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            System.out.println("checkedOUT!");
        }
    }

    private class ReturnEquipmentListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e){
            System.out.println("returned!");
        }
    }

}
