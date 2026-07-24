package java11.Basics.loops;

public class pattern_break {
    public  static  void main(String[] args){
        for(int i =1;i<=5;i++){
            for(int j= 1;j<=i;j++){
                if(j==3) {
                    break;
                }
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
