package java11.Basics.loops;

public class pattern_continue {
    public  static  void main(String[] args){
        for(int i = 5;i>=1;i--){
            for(int j= 1;j<=i;j++){
                if(j==4){
                    continue;
                }
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
