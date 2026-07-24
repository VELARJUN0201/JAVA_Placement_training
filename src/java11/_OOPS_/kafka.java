package java11._OOPS_;
class employee{
    String name;
    int id;
    employee(String name, int id){
        this.name = name;
        this.id = id;
    }
    void display(){
        System.out.println("Name : "+name);
        System.out.println("Id : "+id);
    }
}

public class kafka {
    public static void main(String[] args) {
        employee e1 = new employee("John",123);e1.display();
    }
}
