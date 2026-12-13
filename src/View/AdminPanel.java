package View;

import Model.Equipment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class AdminPanel extends JFrame {

    //field is just one line area is many
    private JTextField addEquipment, editEquipment, id;
    private JTextArea output;
    private JButton logoutButton, addEquipmentButton, viewAllEquipmentButton, editEquipmentButton, removeEquipmentButton;

    public AdminPanel() {
        output = new JTextArea(12, 40);
        output.setEditable(false);

        addEquipment = new JTextField(20);
        editEquipment = new JTextField(20);
        id = new JTextField(20);
        removeEquipmentButton = new JButton("Remove Equipment");
        editEquipmentButton = new JButton("Edit Equipment");
        addEquipmentButton = new JButton("Add New Equipment");
        viewAllEquipmentButton = new JButton("View All Equipment");
        logoutButton = new JButton("Logout");

        JPanel buttons = new JPanel();
        buttons.add(addEquipmentButton);
        buttons.add(addEquipment);
        buttons.add(logoutButton);
        buttons.add(viewAllEquipmentButton);
        buttons.add(removeEquipmentButton);
        buttons.add(new JLabel("Equipment ID: "));
        buttons.add(editEquipment);
        buttons.add(new JLabel("New Name: "));
        buttons.add(id);
        buttons.add(editEquipmentButton);

        add(buttons, BorderLayout.NORTH);
        add(new JScrollPane(output), BorderLayout.SOUTH);

        pack();
    }

    public void removeEquipmentActionListener(ActionListener listener){
        removeEquipmentButton.addActionListener(listener);
    }

    public String getEditEquipmentInput(){
        return editEquipment.getText();
    }

    public String getUpdatedName() {
        return id.getText();
    }

    public void editEquipmentActionListener(ActionListener listener){
        editEquipmentButton.addActionListener(listener);
    }

    public void logoutButtonActionListener(ActionListener listener) {
        logoutButton.addActionListener(listener);
    }

    public void addEquipmentActionListener(ActionListener listener){addEquipmentButton.addActionListener(listener);}

    //getter for text field to add new equipment
    public String getEquipmentEntry(){
        return addEquipment.getText();
    }

    public void viewAllEquipmentActionListener(ActionListener listener){
        viewAllEquipmentButton.addActionListener(listener);
    }


    //method for admin to display all equipment must loop through array of equipment to get all
    public void displayAllEquipment(ArrayList<Equipment> list){
        //initalize text to nothing for bug/error handling purposes
        output.setText("");

        for (Equipment item : list){
            output.append(" ID: " + item.equipmentId +" Name: " + item.getName() + " Available: " + item.isAvailable() + " Checked Out?: " + item.isCheckedOut()+ "\n");
        }

    }

    public void displayUsers(ArrayList<String> users) {
        output.setText("");

        for (String user : users) {
            output.append(user + "\n");
        }
    }
}