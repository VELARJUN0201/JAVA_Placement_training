package java11.fILeio;
import java.io.*;
public class FIS {
    public static void main(String[] args){
        try{
            FileInputStream f=new FileInputStream( "student1.txt");
            int i;
            while((i=f.read())!= -1 ){
                System.out.print((char)i);

            }
            f.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
