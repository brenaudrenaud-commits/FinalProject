package UnitTests;

import Database.Database;
import Database.DatabaseConnection;
import Model.Equipment;
import Model.User;

import org.junit.Test;
import org.junit.Before;

import java.sql.*;
import java.util.UUID;

import static org.junit.Assert.*;

public class DatabaseTest {

    private Database db;
    private int equipmentId;
    private int userId;

    @Before
    public void testInitalization(){
        db = new Database();

        String username = "testUser";
        String name = "testDrill";

        db.createUser(username, "password");

        User u = Database.authenticate(username, "password");
        assertNotNull(u);
        userId = u.getUserId();

        db.insertEquipment(name, true, false, null);

        boolean found = false;

        for (Equipment e : db.getAllEquipment()){
            if (e.getName().equals(name)){
                equipmentId = e.getEquipmentId();
                found = true;
            }
        }
        assertEquals(true, found);
    }

    @Test
    public void testCheckoutTransactionRecord() throws SQLException {

        db.checkOutTransaction(equipmentId, userId, "2026-12-13", "2026-12-20");

        String sql = """
                SELECT * FROM transactions
                WHERE equipmentId = ? AND userId = ?
                """;

        PreparedStatement s = DatabaseConnection.getConnection().prepareStatement(sql);

        s.setInt(1, equipmentId);
        s.setInt(2, userId);

        ResultSet rs = s.executeQuery();

        assertEquals(true, rs.next());
        assertEquals(equipmentId, rs.getInt("equipmentId"));
        assertEquals(userId, rs.getInt("userId"));
        assertEquals("2026-12-13", rs.getString("checkOutDate"));
        assertEquals("2026-12-20", rs.getString("expectedReturnDate"));
        assertNull(rs.getString("actualReturnDate"));
    }

    @Test
    public void testReturnTransactionRecord() throws SQLException {

        db.checkOutTransaction(equipmentId, userId, "2026-12-13", "2026-12-20");
        db.returnTransaction(equipmentId, userId, "2026-12-15");

        String sql = """
                SELECT actualReturnDate FROM transactions
                WHERE equipmentId = ? AND userId = ?
                """;

        PreparedStatement s = DatabaseConnection.getConnection().prepareStatement(sql);
        s.setInt(1, equipmentId);
        s.setInt(2, userId);

        ResultSet rs = s.executeQuery();

        assertEquals(true, rs.next());
        assertEquals("2026-12-15", rs.getString("actualReturnDate"));
    }

    @Test
    public void testDuplicateUsername() throws SQLException {
        String username = "testUser";

        db.createUser(username, "password");
        db.createUser(username, "password");

        String sql = """
                SELECT COUNT(*) FROM users
                WHERE username = ?
                """;

        PreparedStatement s = DatabaseConnection.getConnection().prepareStatement(sql);
        s.setString(1, username);
        ResultSet rs = s.executeQuery();

        assertEquals(true, rs.next());
        assertEquals(1, rs.getInt(1));
    }

}