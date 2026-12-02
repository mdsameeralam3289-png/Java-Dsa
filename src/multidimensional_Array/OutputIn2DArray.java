package multidimensional_Array;
import java.util.Scanner;
public class OutputIn2DArray {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //array input from user
        int[][] arr = new int[3][4];
//        int[][] arr ={{6,5,2,4},{5,7,8,6},{8,5,7,2}};
        for(int i=0; i<3;i++){
            for(int j=0; j<4; j++){
                arr [i][j]= sc.nextInt();
            }
            System.out.println( );
        }
        for(int i=0; i<arr.length;i++){
            for(int j=0; j<arr[0].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println( );
        }
    }
}


