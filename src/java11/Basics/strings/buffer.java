package java11.Basics.strings;
import java.lang.StringBuffer;
public class buffer {
    public  static void main(String[] args){
        StringBuffer sb = new StringBuffer("Java");
        sb.append(" Programming");
        sb.insert(4," full Stack");
        System.out.println(sb);
    }
}
