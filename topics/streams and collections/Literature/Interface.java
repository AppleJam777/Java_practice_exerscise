import java.util.Scanner;;
public class Interface {
    private Scanner scan;
    private BookCollection bookcoll;
    public Interface(Scanner scan){
        this.scan=scan;
        this.bookcoll=new BookCollection();
    }
    public void start(){
        while(true){
            System.out.println("Input the name of the book, empty stops:");
            String bookname = scan.nextLine();
            if(bookname.equals("")){
                break;
            }
            System.out.println("Input the age recommendation: ");
            int agerecc= Integer.valueOf(scan.nextLine());
            Book book = new Book(bookname,agerecc);
            bookcoll.addBook(book);
        }
        System.out.println(bookcoll.bookCount()+" books in total.");
        System.out.println("Books:");
        bookcoll.printer();
    }
}
