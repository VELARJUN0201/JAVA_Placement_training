import java.util.*;
public class task3 {
    public static void main(String[] args){
        HashSet<String> set = new HashSet<>();
        set.add("HTML");
        set.add("CSS");
        set.add("JS");
        set.add("HTML");
        System.out.println(set);
        System.out.println(set.remove("CSS"));
        System.out.println(set.contains("JS"));
        System.out.println(set.size());
        HashSet<Integer> num = new HashSet<>();
        num.add(80);
        num.add(45);
        num.add(30);
        num.add(95);
        for(int i =0; i<num.size();i++){
            System.out.println(num.stream().sorted());
            System.out.println(num);
        }

    }
}