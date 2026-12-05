package multidimensional_Array;

public class ForEachLoop {
    static void main(String[] args) {
        int[][] arr = {{2,5,7,8}, {5,8,6,7}, {8,5,9,7}};
        for(int i=0; i<arr.length;i++){
            for(int ele: arr[i]){
                System.out.print(ele+" ");
            }
            System.out.println();        }
    }
}
