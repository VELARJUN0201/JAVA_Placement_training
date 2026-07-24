package java11._OOPS_;

public class NO_parameter {
    int get_num(){
        return 100;
    }
    public static void main(String[] args) {
        NO_parameter obj = new NO_parameter();
        int result = obj.get_num();
        System.out.println(result);
    }
}
