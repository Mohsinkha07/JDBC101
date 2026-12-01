package dynamic_dao;

import config.DatabaseConfig;

import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class InsertionDynamic {

    Scanner cout = new Scanner(System.in);

    public void createEmplyee() {

        System.out.println("Enter Employee Id");
        int id = cout.nextInt();

        System.out.println("Enter Employee Name");
        String name = cout.next();
        cout.nextLine();
        System.out.println("Enter Employee Department");
        String department = cout.nextLine();

        System.out.println("Enter Employee Salary");
        double salary = cout.nextDouble();

       try{
           String query = "INSERT INTO employe VALUES("+id+",'"+name+"','"+department+"',"+salary+")";
           Statement statement = DatabaseConfig.getInstance();
           int row = statement.executeUpdate(query);
           if(row>0){
               System.out.println( "Employee inserted successfully");
           }
           else{
               System.out.println( "Insertion failed");
           }
       } catch (SQLException e) {
           throw new RuntimeException(e);
       }

    }
}
