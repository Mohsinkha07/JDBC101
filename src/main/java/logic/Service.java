package logic;

import dynamic_dao.InsertionDynamic;
import static_dao.Deletion;
import static_dao.Insertion;
import static_dao.Retrivel;
import static_dao.Updation;

public class Service {

    Insertion insertion = new Insertion();
    Retrivel retrivel = new Retrivel();
    Updation updation = new Updation();
    Deletion deletion = new Deletion();
    InsertionDynamic insertionDynamic = new InsertionDynamic();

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

    public void delete(){
        deletion.delete();
    }

    public void setEmploye() {
        insertionDynamic.createEmplyee();
    }
}
