package tasks;
class shape{
    void draw(){
        System.out.println("Draw");
    }
}
class circle extends shape{
    void draw(){
        System.out.println("Circle");
    }
}
class rectangle extends shape{
    void draw(){
        System.out.println("Rectangle");
    }
}
class triangle extends shape{
    void draw(){
        System.out.println("Triangle");
    }
}
class square extends shape{
    void draw(){
        System.out.println("Square");
    }
}
public class poly2 {
    public static void main(String[] args) {
        shape obj = new shape();
        obj.draw();
        circle obj1 = new circle();
        obj1.draw();
        rectangle obj2 = new rectangle();
        obj2.draw();
        square obj3 = new square();
        obj3.draw();
        triangle obj4 = new triangle();
        obj4.draw();
    }
}
