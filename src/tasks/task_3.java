package tasks;
class employee{
    String name;
    int id;
    double salary;
    void display(){
        System.out.println("Name:"+name);
        System.out.println("Id:"+id);
        System.out.println("Salary:"+salary);
        System.out.println();
    }
}
public class task_3 {
    public static void main(String[] args) {
        employee e1 = new employee();
        e1.name="Jack";
        e1.id=1;
        e1.salary=25000;
        employee e2 = new employee();
        e2.name="John";
        e2.id=2;
        e2.salary=25000;
        employee e3 = new employee();
        e3.name="Jonas";
        e3.id=3;
        e3.salary=25000;
        e1.display();
        e2.display();
        e3.display();
    }
}
