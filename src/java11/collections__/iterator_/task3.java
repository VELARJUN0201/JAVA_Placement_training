package java11.collections__.iterator_;
import java.util.*;
public class task3 {
    public static void main(String[] args) {
        ArrayList<String> a = new ArrayList<>();
        a.add("HTML");
        a.add("CSS");
        a.add("JS");
        Iterator<String> it = a.iterator();
        while (it.hasNext()) {
            if(it.next().equals("JS")) {
                it.remove();
            }
        }
    }
}
