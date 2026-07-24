package tasks;

class student2{
    String name;
    int roll_no;
    void display(){
        System.out.println("name : "+name);
        System.out.println("roll_no : "+roll_no);
    }
}
public class std {
    public static void main(String[] args) {
        student2 s1 = new student2();
        s1.name="Jack";
        s1.roll_no=234345;
        s1.display();
    }
}
