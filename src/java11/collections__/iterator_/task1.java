package java11.collections__.iterator_;
import java.util.ArrayList;
import java.util.Iterator;
public class task1 {
    public static void main(String[] args) {
        ArrayList a = new ArrayList();
        a.add("one");
        a.add("two");
        a.add("three");
        a.add("four");
        a.add("five");
        Iterator<String> it = a.iterator();
        int count = 0;
        while (it.hasNext()) {
            System.out.println(it.next());
            count++;
        }
        System.out.println(count);
    }

}
