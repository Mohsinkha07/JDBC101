package static_dao;

import config.DatabaseConfig;

import java.sql.SQLException;
import java.sql.Statement;

public class Insertion {
    public String setValue(){
        String query = """
                INSERT INTO employe
                VALUES(106,'Nigger6','mechnical',66000.99)
                """;
        try{
            Statement statement = DatabaseConfig.getInstance();
            int row = statement.executeUpdate(query);
            String finalRow = String.valueOf(row);
            return finalRow + "Data inserted sucessfully";
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
