package java11._OOPS_;
class student1{
    String name ;
    int age ;
    void display(){
        System.out.println("Name : "+name);
        System.out.println("Age : "+age);
    }
}

public class Main {
    public static void main(String[] args) {
        student1 s1 = new student1();
        s1.name="vel";
        s1.age=19;
        student1 s2 = new student1();
        s2.name="arjun";
        s2.age=19;
        s1.display();
        s2.display();
    }
}
