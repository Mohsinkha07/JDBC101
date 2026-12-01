package static_dao;

import config.DatabaseConfig;

import java.sql.SQLException;
import java.sql.Statement;

public class Updation {

    public void update(){

        String query = """
                Update employe
                set salary = 9000
                where id = 101
                """;
        Statement statement = DatabaseConfig.getInstance();

        try{
            int row = statement.executeUpdate(query);
            if(row>0){
                System.out.println("Update Successfull");
            }
            else{
                System.out.println("update failed ");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
