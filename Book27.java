public class Book27 {
    public String isbn;
    public String title;

    public Book27(String isbn, String title){
        this.isbn=isbn;
        this.title=title;
    }

    public String toString(){
        return "ISBN: " +this.isbn +"Title :" + this.title;
    }
}
