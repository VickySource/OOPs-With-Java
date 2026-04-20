 public class BookMangement {


    // here we pass the object to funtion
    //dummy implemention demo
    public boolean checkOut(Student student, Book book)
    {
        // as title shows an error we need to create a method to acces as indvidually
        //System.out.println("Student " + student.Name + "is taking book" + book.Title());

        //As of now it wont show eeror we craee public method to retrive book title
        System.out.println("Student " + student.Name + " is taking book " + book.get_title());

        return true;
    }

    public boolean Return(Student student, Book book)
    {
        System.out.println("Student " + student.Name + "  is returning book " + book.get_title());
        return true;
    }
 
     
 }
 