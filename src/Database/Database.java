package Database;

import Model.Equipment;
import java.sql.*;
import java.util.ArrayList;

public class Database {
    private static Connection connection;

    public Database() {
        try {
            connection = DatabaseConnection.getConnection();
            initialize();
        } catch (SQLException e) {
            throw new RuntimeException("Could not initialize database", e);
        }
    }

    public static void initialize() {
        String createEquipment = """
                CREATE TABLE IF NOT EXISTS equipment (
                    equipmentId INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    checkOutDate TEXT,
                    returnDate TEXT,
                    available BOOLEAN,
                    checkedOut BOOLEAN
                )
                """;

        try {
            //create statement
            Statement statement = connection.createStatement();

            statement.execute(createEquipment);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    //INSERT INTO equipment(name, checkOutDate, returnDate, available, checkedOut)

    public void insertEquipment(String name) {
        String insert= """
                INSERT INTO equipment(name)
                VALUES (?)
                """;

        try{
            PreparedStatement animal = connection.prepareStatement(insert);
            //set question marks to type
            animal.setString(1, name);
            //animal.setString(2, checkOutDate);
            //animal.setString(3, returnDate);
            //animal.setBoolean(4, available);
            //animal.setBoolean(5, checkedOut);
            animal.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    //select statement
    public ArrayList<Equipment> getAllEquipment(){
        //create temp array list
        ArrayList<Equipment> list = new ArrayList<Equipment>();

        String select = """
                SELECT *
                FROM equipment
                """;

        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(select);

            while(resultSet.next()){
                Equipment equipment = new Equipment(resultSet.getString("name"));

                equipment.setCheckOutDate(resultSet.getString("checkOutDate"));
                equipment.setReturnDate(resultSet.getString("returnDate"));
                equipment.setAvailable(resultSet.getBoolean("available"));
                equipment.setCheckedOut(resultSet.getBoolean("checkedOut"));

                list.add(equipment);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    //update
    public void updateEquipment(Equipment equipment){
        String update = """
                UPDATE equipment
                SET checkOutDate = ?, returnDate = ?,
                available = ?, checkedOut = ?
                WHERE name = ?
                """;

        try {

            PreparedStatement s = connection.prepareStatement(update);
            //set question marks to type
            s.setString(1, equipment.getCheckOutDate());
            s.setString(2, equipment.getReturnDate());
            s.setBoolean(3, equipment.isAvailable());
            s.setBoolean(4, equipment.isCheckedOut());
            s.setString(5, equipment.getName());
            s.executeUpdate();
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }



}
