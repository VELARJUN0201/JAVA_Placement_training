package java11.Basics.loops;

public class Continue_task2 {
    public  static  void  main(String[] args){
        for(int i =1;i<=20;i+=2){
            if(i==15){
                continue;
            }
            System.out.println(i);
        }
    }
}
