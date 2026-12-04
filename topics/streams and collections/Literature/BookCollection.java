import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
public class BookCollection {
    private ArrayList<Book> booklist;
    public BookCollection(){
        this.booklist=new ArrayList<>();
    }
    public void addBook(Book book){
        booklist.add(book);
    }
    public int bookCount(){
        int count=0;
        for (Book x : booklist) {
            count++;
        }
        return count;
    }
    public void printer(){
        Comparator<Book> comparator = Comparator
        .comparing(Book::getAge)
        .thenComparing(Book::getName);
        Collections.sort(booklist,comparator);
        for(Book x : booklist){
            System.out.println(x.toString());
        }
    }
}
