package static_dao;

import config.DatabaseConfig;

import java.sql.SQLException;
import java.sql.Statement;

public class Deletion {
    public void delete(){

        String query = """
                delete from employe
                where id = 101
                """;
        Statement statement = DatabaseConfig.getInstance();

        try{
            int row = statement.executeUpdate(query);
            if(row>0){
                System.out.println("delete Successfull");
            }
            else{
                System.out.println("delete failed ");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
