package multidimensional_Array;

public class OutputIn2DArray {
    static void main(String[] args) {
//        int[][] arr = new int[3][4];
        int[][] arr ={{6,5,2,4},{5,7,8,6},{8,5,7,2}};
        for(int i=0; i<3;i++){
            for(int j=0; j<4; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}