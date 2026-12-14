package Model;

import Database.Database;
import java.time.LocalDate;
import java.util.ArrayList;

import static java.time.LocalTime.now;

public class EquipmentModel {

    private Database database;

    public EquipmentModel() {
        database = new Database();
    }


    //method to check out equipment
    //add in user id and expected return date
    public void checkOutEquipment(String getName, int userId, String expectedReturnDate){
        //create temp array list
        ArrayList<Equipment> list = database.getAllEquipment();
        //call select statement to get information


        for (Equipment e : list) {
            if (!e.isCheckedOut() && getName.equals(e.getName())){
                e.setCheckedOut(true);
                e.setAvailable(false);
                e.setCheckOutDate(String.valueOf(LocalDate.now()));

                //call database UPDATE sql passing e so we get current equipment
                //database.updateEquipment(e);

                //update database with all current values (getter) being pased into constructor now
                //new method in database to track transactions
                database.checkOutTransaction(e.getEquipmentId(), userId, e.getCheckOutDate(), expectedReturnDate);

                System.out.println(e.getName() + " Checked Out On: " + e.getCheckOutDate() + " Availability Status: " + e.isAvailable());
            }
        }
    }

    public void returnTransaction(String equipmentName, int userId) {

        ArrayList<Equipment> list = database.getAllEquipment();

        for (Equipment e : list) {
            if (e.isCheckedOut() && equipmentName.equals(e.getName())){
                int equipmentId = e.getEquipmentId();
                e.setCheckedOut(false);
                e.setAvailable(true);
                e.setCheckOutDate(null);
                LocalDate returnDate = LocalDate.now();

                database.returnTransaction(equipmentId, userId, String.valueOf(returnDate));

                System.out.println(e.getName() + " Returned On: " + e.getReturnDate() + " Availability Status: " + e.isAvailable());
            }
        }
    }


    //method attached to sql insert statement initalizing a new equipment as available, not checked out, and no userid attached
    public void insertEquipment(Equipment item) {
       database.insertEquipment(item.getName(), true, false, null);
    }

    public ArrayList<Equipment> viewAllEquipment() {
        return database.getAllEquipment();
    }

    public void editEquipment(int equipmentId, String updatedName) {
        database.editEquipment(equipmentId, updatedName);
    }

    public void removeEquipment(int equipmentId) {
        database.removeEquipment(equipmentId);
    }

    public ArrayList<Equipment> viewAvailable() {
        return database.getAllAvailableEquipment();
    }

}
