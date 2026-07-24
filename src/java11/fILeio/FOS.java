package java11.fILeio;
import java.io.*;
public class FOS {
    public static void main(String[] args) {
        try{
            FileOutputStream f = new FileOutputStream("Output.txt");
            String s = "Welcome to Java Class.";
            byte[] b = s.getBytes();
            f.write(b);
            f.close();
            System.out.println("Written Successfully");
        }catch(Exception e){
            System.out.println(e);
        }
    }
}
