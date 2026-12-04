import java.sql.Connection;
import java.sql.SQLException;

public class EquipmentModel {

    private static Connection connection;

    public EquipmentModel() {
        try {
            connection = EquipmentDatabaseConnection.getConnection();
        } catch (SQLException e) {
            throw new RuntimeException("Could not initialize database", e);
        }
    }

}
