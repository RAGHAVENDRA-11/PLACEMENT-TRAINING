 import java.util.regex.*;
public class ccc {
    public static void main(String[] args) {
        Pattern p = Pattern.compile("[0-9]+");
        Pattern p1 = Pattern.compile("[a-zA-Z]+");
        Matcher m = p1.matcher("Hello123java445");
        while (m.find()) {
            System.out.println(m.group());
        }
    }
} {
    
}
