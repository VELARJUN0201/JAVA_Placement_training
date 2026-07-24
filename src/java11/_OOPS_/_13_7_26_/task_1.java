package java11._OOPS_._13_7_26_;


public class task_1 {
    int area(int side) {
        System.out.println("Area of Square : " + (side * side));
        return 0;
    }
    int area(int len, int side) {
        System.out.println("Area of Rectangle : " + (len * side));
        return 0;
    }
    public static void main(String[] args) {
        task_1 obj = new task_1();
        obj.area(10);
        obj.area(10,20);
    }
}