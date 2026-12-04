import java.util.ArrayList;
public class Book {
    private String b_name;
    private int b_age;
    public Book (String bookname,int agerecc){
        this.b_name=bookname;
        this.b_age=agerecc;
    }
    public String getName(){
        return this.b_name;
    }
    public int getAge(){
        return this.b_age;
    }
    public String toString(){
        return this.getName()+" (recommended for "+this.getAge()+" year-olds or older";
    }
}
