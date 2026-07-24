package java11.Basics.Arrays;
import java.util.Arrays;
public class _2Darrray {
    public  static void main(String[] args){
        int[][] arr = {{20,10,0},{30,40,50},{80,90,60}};
        for(int i = 0;i<arr.length;i++){
            for(int j = 0;j<arr.length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println(Arrays.deepToString(arr));
    }
}
