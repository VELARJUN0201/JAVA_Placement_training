
package java11.collections__.iterator_;
import java.util.LinkedList;
import java.util.Iterator;
public class task5 {
    public static void main(String[] args) {
        LinkedList a = new LinkedList<>();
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
