
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

public class LiteracyComparison {
    
    public static void main(String[] args) {
        for (String string : read("literacy.csv")) {
            System.out.println(string);
        }


    }
    public static ArrayList<String> read (String file){
        ArrayList<String> list1 = new ArrayList<>();
        try{
            Files.lines(Paths.get(file))
            .map(row->row.split(","))
            .filter(parts->parts.length>=6)
            .sorted((p1,p2)->{
                return Double.compare(Double.parseDouble(p1[5]),Double.parseDouble(p2[5]));
            })
            .map(parts -> new String(parts[3]+" ("+parts[4]+"),"+parts[2].replace(" (%)", "")+", "+parts[5]))
            .forEach(String-> list1.add(String));
        } catch(Exception e){
            System.out.println("error "+e);
        }
        return list1;
    }
}
