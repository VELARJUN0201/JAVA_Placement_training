package java11._OOPS_;

class student{
    String name = "Anbu";
    int age = 25;
    void display(){
        System.out.println("Name : "+name);
        System.out.println("Age : "+age);
    }
}

public class main_demo {
    public static void main(String[] args) {
        student s1 = new student();
        s1.display();
    }
}
