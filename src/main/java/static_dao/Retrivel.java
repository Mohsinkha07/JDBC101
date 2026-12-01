package static_dao;

import config.DatabaseConfig;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Retrivel {


    public List<String> getValues(){
        String sql = "SELECT * FROM employe";
        List<String> list = new ArrayList<>();

        try {
            Statement statement = DatabaseConfig.getInstance();
            ResultSet resultSet = statement.executeQuery(sql);

            while(resultSet.next()){
                int id = resultSet.getInt(1);
                String name = resultSet.getString(2);
                String dep = resultSet.getString(3);
                double sal = resultSet.getDouble(4);

                String row = new StringBuilder().append('(').append(id)
                        .append(',').append(name)
                        .append(',').append(dep)
                        .append(',').append(sal)
                        .append(')').toString();

                list.add(row);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return list;
    }

}
