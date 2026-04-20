import java.lang.reflect.Constructor;

import javax.management.NotificationEmitter;

public class Student {
    
    //Members of variables of class 

    private static int count = 0;

    public String Name;
    public int Age;
    
    private String Course;
    private int ID;

    protected String HomeTown;



    //Constructor method will not have any return type including void
    //Constructor is a special function or method to create objects

    public Student(String Name, int Age,String HomeTown)
    {
        this.Name = Name;
        this.Age = Age;
        this.HomeTown = HomeTown;
        this.register();
    }

    // this is contructor which does not take any inputs
    public Student()
    {

    }

    //speacial funtion contructor which only take name as input 
    public Student(String name)
    {
        this.Name = name;
    }

    //methods of class

    public String get_Name()
    {
        return this.Name;
    }

    public int get_Age()
    {
        return this.Age;
    }

    public String get_Course()
    {
        return this.Course;
    }

    public String get_HomeTown()
    {
        return this.HomeTown;
    }


    private int register()
    {
        count++;
        this.ID = count;
        return this.ID;
    }


    private void updateName(String Name)
    {
        this.Name = Name;
    }

    protected void  upadteAge(int Age)
    {
        this.Age = Age;
        //  return this.upadteAge(Age);
    }

    
}
