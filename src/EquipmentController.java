import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EquipmentController {

    private EquipmentView view;
    private EquipmentModel model;
    private final Equipment item = new Equipment();

    public EquipmentController(EquipmentView view){
        this.view = view;
        this.model = new EquipmentModel();

        view.CheckoutTransactionActionListener(new CheckoutTransactionListener());
        view.ReturnEquipmentActionListener(new ReturnEquipmentListener());

        view.setVisible(true);
    }

    private class CheckoutTransactionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            model.checkOutEquipment(item);
        }
    }

    private class ReturnEquipmentListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e){
            model.returnEquipment(item);
        }
    }

}
