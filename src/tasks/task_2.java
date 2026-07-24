package tasks;
class car{
    String Brand;
    String model;
    double price;
    void display(){
        System.out.println("Brand:"+Brand);
        System.out.println("Model:"+model);
        System.out.println("Price:"+price+"\n");
    }
}
public class task_2 {
    public static void main(String[] args) {
        car c1 = new car();
        c1.Brand="toyota";
        c1.model="supra 3000";
        c1.price=3000000;
        car c2 = new car();
        c2.Brand="maruthi suzuki";
        c2.model="Alto";
        c2.price=200000;
        c1.display();
        c2.display();
    }
}
