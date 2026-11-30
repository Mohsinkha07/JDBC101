package logic;

import dao.Insertion;
import dao.Retrivel;
import dao.Updation;

import java.awt.*;
import java.sql.*;

public class Service {

    Insertion insertion = new Insertion();
    Retrivel retrivel = new Retrivel();
    Updation updation = new Updation();
    public void insertion(){
       String result = insertion.setValue();
        System.out.println(result);
    }

    public void select(){
        System.out.println( retrivel.getValues());
    }

    public void update(){
        updation.update();
    }
}
