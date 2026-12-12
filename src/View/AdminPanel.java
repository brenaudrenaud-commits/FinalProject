package View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class AdminPanel extends JFrame {

    //field is just one line area is many
    private JTextField addEquipment;
    private JTextArea output;
    private JButton logoutButton, addEquipmentButton;

    public AdminPanel() {
        output = new JTextArea(12, 40);
        output.setEditable(false);

        addEquipment = new JTextField(20);
        addEquipmentButton = new JButton("Add New Equipment");

        logoutButton = new JButton("Logout");

        JPanel buttons = new JPanel();
        buttons.add(addEquipmentButton);
        buttons.add(addEquipment);
        buttons.add(logoutButton);

        add(buttons, BorderLayout.NORTH);
        add(new JScrollPane(output), BorderLayout.SOUTH);

        pack();
    }

    public void logoutButtonActionListener(ActionListener listener) {
        logoutButton.addActionListener(listener);
    }

    public void addEquipmentActionListener(ActionListener listener){addEquipmentButton.addActionListener(listener);}

    //getter for text field to add new equipment
    public String getEquipmentEntry(){
        return addEquipment.getText();
    }

    public void displayUsers(ArrayList<String> users) {
        output.setText("");

        for (String user : users) {
            output.append(user + "\n");
        }
    }
}