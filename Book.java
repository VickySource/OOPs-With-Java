public class Book {


    private String Title;
    private String Author;
    private String Category;
    private int id;

   
    public Book(String title, String Author, String category, int id)
    {
        this.Title = title;
        this.Author = Author;
        this.Category = category;
        this.id = id;
    }

     

    

    public Book(String title)
    {
        this.Title = title;
    }


    public void printBookDeatils()
    {
        System.out.println(this.Title);
        System.out.println(this.Author);
        System.out.println(this.Category);
        System.out.println(this.id);
    }


    public String get_title()
    {
        return this.Title;
    }
}
