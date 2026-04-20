public class Application {
    public static void main(String [ ]args)
    {
       // Student - // custom data type
        //int  -// primitive data type

        int demo = 5; //  creating na integer obj ass value 5 in stack memory

        // Declared the variable newStudent and created an obj of type student 
        Student newStudent = new Student();// craeting heap memory dynamic memory allocating
        
        // Access the public variables
        newStudent.Name = "Vicky";
        newStudent.Age = 40;
        newStudent.HomeTown = "Arakere Mandya";

        //newStudent.updateName(); // we cant access priavte metods like this compiler wont allow 

    // access or invoke or calling public metods of the class  objects new student 
     System.out.println("Student Name is " + newStudent.get_Name());
     System.out.println("Student Age is " + newStudent.get_Age());
     System.out.println("Student HomeTown is " + newStudent.get_HomeTown());

      //newStudent.ID; you cant acces priavate members like this 
      
        // runtime error NullPointerException not a compilation error 
      Student seconddStudent  = null;
      if (seconddStudent!= null) // This would dead code this will never be excuted
      {
         seconddStudent.Name = "vikas";
      }

      //creating another student object with constructer taking as input 
      seconddStudent  = new Student("abhi", 45, "Mysore");

      System.out.println("--------------------------");
      System.out.println("Student Name is " + seconddStudent.get_Name());
      System.out.println("Student Age is " + seconddStudent.get_Age());
      System.out.println("Student HomeTown is " + seconddStudent.get_HomeTown());


      BookMangement operations = new BookMangement();
      Book  book1 = new Book( "DSA with java", 
                             "Dr. vinay ",
                           "coding", 1);
 
            
      operations.checkOut(seconddStudent,book1);
      operations.checkOut(newStudent,book1);

      operations.Return(newStudent, book1);
     

      

    }
}
