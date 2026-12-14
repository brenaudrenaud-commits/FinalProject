package Database;

import Model.Equipment;
import java.sql.*;
import java.util.ArrayList;

import Model.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class Database {

    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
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
                    checkedOut BOOLEAN,
                    userId INTEGER,
                    FOREIGN KEY (userId) REFERENCES users(userId)
                )
                """;

        String createUser = """
                CREATE TABLE IF NOT EXISTS users (
                    userId INTEGER PRIMARY KEY AUTOINCREMENT,
                    role TEXT,
                    username TEXT,
                    passwordHash TEXT,
                    isAdmin BOOLEAN
                )
                """;

        String createTransaction = """
                CREATE TABLE IF NOT EXISTS transactions (
                    transactionId INTEGER PRIMARY KEY AUTOINCREMENT,
                    userId,
                    equipmentId,
                    checkOutDate TEXT,
                    expectedReturnDate TEXT,
                    actualReturnDate TEXT,
                    FOREIGN KEY (userId) REFERENCES users(userId),
                    FOREIGN KEY (equipmentId) REFERENCES equipment(equipmentId)
                )
                """;

        try {
            //create statement
            Statement statement = connection.createStatement();

            //FOREIGN key constraints
            statement.execute("PRAGMA foreign_keys = ON");

            statement.execute(createUser);
            statement.execute(createEquipment);
            statement.execute(createTransaction);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void insertEquipment(String name, Boolean available, Boolean checkedOut, Integer userId) {
        String insert= """
                INSERT INTO equipment(name, available, checkedOut, userId)
                VALUES (?, ?, ?, ?)
                """;

        try{
            PreparedStatement equipment = connection.prepareStatement(insert);
            //set question marks to type
            equipment.setString(1, name);
            equipment.setBoolean(2, available);
            equipment.setBoolean(3, checkedOut);
            //since i initalize new equipment with null user id, must handle it
            if(userId == null){
                equipment.setNull(4, Types.INTEGER);
            } else {
                equipment.setInt(4, userId);
            }
            equipment.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    //select statement
    public ArrayList<Equipment> getAllAvailableEquipment(){
        //create temp array list
        ArrayList<Equipment> list = new ArrayList<Equipment>();

        String select = """
                SELECT *
                FROM equipment
                WHERE available = true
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
                equipment.setEquipmentId(resultSet.getInt("equipmentId"));

                list.add(equipment);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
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
                equipment.setEquipmentId(resultSet.getInt("equipmentId"));

                list.add(equipment);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public void returnTransaction(int equipmentId, int userId, String returnDate) {
        String status = """
                UPDATE equipment
                SET available = true, checkedOut = false, checkOutDate = NULL, userId = NULL, returnDate = ?
                WHERE userId = ? AND equipmentId = ? AND available = false AND checkedOut = true
                """;

        //update existing transaction with actual return date which is null befroe return
        String transactions = """
                UPDATE transactions
                SET actualReturnDate = ?
                WHERE userId = ? AND equipmentId = ? AND actualReturnDate IS NULL
                """;

        try {

            //prepared statment for status update
            PreparedStatement statement = connection.prepareStatement(status);
            statement.setString(1, returnDate);
            statement.setInt(2, userId);
            statement.setInt(3, equipmentId);
            //validation checking to see if rows where not updated in which case we shouldn't proceed
            //create local variable rowsUpdated as a counter then do execute, after execute perform a check to see if counter was updated
            int rowsUpdated = statement.executeUpdate();
            if (rowsUpdated == 0) {
                throw new SQLException("equipment is either unavailable or doesn't exist");
            }


            //prepared statment for transactions insert
            PreparedStatement statement2 = connection.prepareStatement(transactions);
            statement2.setString(1, returnDate);
            statement2.setInt(2, userId);
            statement2.setInt(3, equipmentId);
            statement2.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    //transactions!!
    //method to track transactions taking in all parameters related to a transaction, equipment and user id
    //to track which equipment was checked out by which user on which date with their expected return date
    public void checkOutTransaction(int equipmentId, int userId, String checkOutDate, String expectedReturnDate){
        String status = """
                UPDATE equipment
                SET available = false, checkedOut = true, checkOutDate = ?, userId = ?
                WHERE equipmentId = ? AND available = true AND checkedOut = false
                """;

        //record the transaction into the transaction table
        String transactions = """
                INSERT INTO transactions (userId, equipmentId, checkOutDate, expectedReturnDate)
                VALUES (?,?,?,?)
                """;

        try {

            //prepared statment for status update
            PreparedStatement statement = connection.prepareStatement(status);
            statement.setString(1, checkOutDate);
            statement.setInt(2, userId);
            statement.setInt(3, equipmentId);
            //validation checking to see if rows where not updated in which case we shouldn't proceed
            //create local variable rowsUpdated as a counter then do execute, after execute perform a check to see if counter was updated
            int rowsUpdated = statement.executeUpdate();
            if (rowsUpdated == 0) {
                throw new SQLException("equipment is either unavailable or doesn't exist");
            }


            //prepared statment for transactions insert
            PreparedStatement statement2 = connection.prepareStatement(transactions);
            statement2.setInt(1, userId);
            statement2.setInt(2, equipmentId);
            statement2.setString(3, checkOutDate);
            statement2.setString(4, expectedReturnDate);
            statement2.executeUpdate();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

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

    public void editEquipment(int equipmentId, String updatedName){
        String update = """
                UPDATE equipment
                SET name = ?
                WHERE equipmentId = ?
                """;

        try {
            PreparedStatement s = connection.prepareStatement(update);

            s.setString(1, updatedName);
            s.setInt(2, equipmentId);

            s.executeUpdate();
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    //validation to create an account
    public void createUser(String username, String password){

        //validation for null input
        if (username.isBlank() || password.isBlank()){
            System.out.println("username and password cant be empty");
            return;
        }

        //check if user name doesnt exist
        if (findUser(username) == null){

            //if doesnt exist call insert user and provide inputed username
            // and hardcoded roll becasue users cannot create admin account
            insertUser(username, password, "BORROWER", false);
        } else {
            System.out.println("Username already exists");
        }
    }

    public void insertUser(String username, String password, String role, boolean isAdmin){
        //take in plain text password but my table has the bCrypt hash
        String passwordHash = encoder.encode(password);

        String insertUser = """
                INSERT INTO users(username, passwordHash, role, isAdmin)
                VALUES (?,?,?,?)
                """;

        try {
            PreparedStatement s = connection.prepareStatement(insertUser);
            s.setString(1, username);
            s.setString(2, passwordHash);
            s.setString(3, role);
            s.setBoolean(4, isAdmin);
            s.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static User findUser(String username) {
        String sql = """
                SELECT userId, username, passwordHash, role
                FROM users
                WHERE username = ?
                """;

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, username);


            //prepared statements return a result set
            ResultSet resultSet = preparedStatement.executeQuery();

            //if excpects one result set while expects many both are still resultSet.next() to see if there is a next value
            if (resultSet.next()) {
                return new User(
                        resultSet.getInt("userId"),
                        resultSet.getString("username"),
                        resultSet.getString("passwordHash"),
                        resultSet.getString("role")
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException("Could not look up user", e);
        }

        return null;
    }


    public static User authenticate(String username, String password) {
        User user = findUser(username);

        if(user != null && encoder.matches(password, user.getPasswordHash())){
            return user;
        }

        //either didn't find a user or null
        return null;

    }

    public void removeEquipment(int equipmentId) {
        String delete = """
                DELETE FROM equipment
                WHERE equipmentId = ? AND checkedOut = false
                """;

        try {
            PreparedStatement s = connection.prepareStatement(delete);

            s.setInt(1, equipmentId);
            s.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
