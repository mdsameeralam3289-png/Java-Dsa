package multidimensional_Array;
import java.util.Scanner;
public class sumofArray {
    public static void main(String[] args) {

        int[][] arr = {{2,5,7,8}, {5,8,6,7}, {8,5,9,7}};

        int sum = 0;

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                sum += arr[i][j];
            }
        }

        System.out.println(sum);
    }
}